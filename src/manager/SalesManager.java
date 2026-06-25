package manager;

import model.Product;
import model.Transaction;
import util.FileHandler;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class SalesManager {

    private List<Transaction> transactions;
    private InventoryManager inventoryManager;

    public SalesManager(List<Transaction> transactions, InventoryManager inventoryManager) {
        this.transactions = transactions;
        this.inventoryManager = inventoryManager;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void recordSale(Scanner scanner) {
        System.out.println("\n--- Record a Sale ---");

        System.out.print("Enter product ID: ");
        String productId = scanner.nextLine().trim();
        if (productId.isEmpty()) {
            System.out.println("Error: Product ID cannot be empty.");
            return;
        }

        Product product = inventoryManager.findProductById(productId);
        if (product == null) {
            System.out.println("Error: Product not found with ID: " + productId);
            return;
        }

        int quantity;
        try {
            System.out.print("Enter quantity to sell: ");
            quantity = Integer.parseInt(scanner.nextLine().trim());
            if (quantity <= 0) {
                System.out.println("Error: Quantity must be greater than zero.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid quantity. Please enter a whole number.");
            return;
        }

        if (quantity > product.getQuantityInStock()) {
            System.out.println("Error: Insufficient stock for " + product.getProductName()
                    + ". Available quantity: " + product.getQuantityInStock());
            return;
        }

        product.setQuantityInStock(product.getQuantityInStock() - quantity);

        double totalAmount = product.getPrice() * quantity;
        String transactionId = generateTransactionId();
        String transactionDate = LocalDate.now().toString();

        Transaction transaction = new Transaction(transactionId, product.getProductId(),
                product.getProductName(), quantity, totalAmount, transactionDate);
        transactions.add(transaction);

        FileHandler.appendTransaction(transaction);
        FileHandler.saveAllProducts(inventoryManager.getProducts());

        System.out.println("\nSale recorded successfully!");
        System.out.println("  Product:       " + product.getProductName());
        System.out.println("  Quantity Sold: " + quantity);
        System.out.printf("  Total Amount:  $%.2f%n", totalAmount);
    }

    public void viewAllTransactions() {
        System.out.println("\n--- All Transactions ---");
        if (transactions.isEmpty()) {
            System.out.println("No sales have been recorded yet.");
            return;
        }

        String format = "| %-10s | %-10s | %-20s | %10s | %12s | %-12s |%n";
        String separator = "+------------+------------+----------------------+------------+--------------+--------------+";

        System.out.println(separator);
        System.out.printf(format, "TXN ID", "Product ID", "Product Name", "Qty Sold", "Total Amt", "Date");
        System.out.println(separator);
        for (Transaction t : transactions) {
            System.out.printf(format,
                    t.getTransactionId(),
                    t.getProductId(),
                    truncate(t.getProductName(), 20),
                    String.valueOf(t.getQuantitySold()),
                    String.format("$%.2f", t.getTotalAmount()),
                    t.getTransactionDate());
        }
        System.out.println(separator);
    }

    private String generateTransactionId() {
        int maxId = 0;
        for (Transaction t : transactions) {
            String id = t.getTransactionId();
            if (id.startsWith("TXN-")) {
                try {
                    int num = Integer.parseInt(id.substring(4));
                    if (num > maxId) {
                        maxId = num;
                    }
                } catch (NumberFormatException e) {
                    // skip malformed IDs
                }
            }
        }
        return String.format("TXN-%03d", maxId + 1);
    }

    private String truncate(String str, int maxLen) {
        if (str.length() > maxLen) {
            return str.substring(0, maxLen - 3) + "...";
        }
        return str;
    }
}
