package report;

import model.Product;
import model.Transaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportGenerator {

    private List<Product> products;
    private List<Transaction> transactions;

    public ReportGenerator(List<Product> products, List<Transaction> transactions) {
        this.products = products;
        this.transactions = transactions;
    }

    public void inventorySummary() {
        System.out.println("\n========== Inventory Summary Report ==========");

        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
            System.out.println("================================================");
            return;
        }

        int totalProducts = products.size();
        double totalStockValue = 0;
        int outOfStockCount = 0;

        for (Product p : products) {
            totalStockValue += p.getPrice() * p.getQuantityInStock();
            if (p.getQuantityInStock() == 0) {
                outOfStockCount++;
            }
        }

        System.out.println("Total number of products : " + totalProducts);
        System.out.printf("Total stock value        : $%.2f%n", totalStockValue);
        System.out.println("Out of stock products    : " + outOfStockCount);

        List<Product> sorted = new ArrayList<>(products);
        sorted.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));

        System.out.println("\nTop 3 Most Expensive Products:");
        int count = Math.min(3, sorted.size());
        for (int i = 0; i < count; i++) {
            Product p = sorted.get(i);
            System.out.printf("  %d. %s — $%.2f%n", i + 1, p.getProductName(), p.getPrice());
        }

        System.out.println("================================================");
    }

    public void salesSummary() {
        System.out.println("\n========== Sales Summary Report ==========");

        if (transactions.isEmpty()) {
            System.out.println("No sales transactions recorded.");
            System.out.println("=============================================");
            return;
        }

        int totalTransactions = transactions.size();
        double totalRevenue = 0;
        double highestAmount = 0;
        Transaction highestTransaction = null;

        Map<String, Integer> productQuantityMap = new HashMap<>();
        Map<String, String> productNameMap = new HashMap<>();

        for (Transaction t : transactions) {
            totalRevenue += t.getTotalAmount();

            if (t.getTotalAmount() > highestAmount) {
                highestAmount = t.getTotalAmount();
                highestTransaction = t;
            }

            productQuantityMap.merge(t.getProductId(), t.getQuantitySold(), Integer::sum);
            productNameMap.put(t.getProductId(), t.getProductName());
        }

        String bestSellingId = null;
        int maxQuantity = 0;
        for (Map.Entry<String, Integer> entry : productQuantityMap.entrySet()) {
            if (entry.getValue() > maxQuantity) {
                maxQuantity = entry.getValue();
                bestSellingId = entry.getKey();
            }
        }

        System.out.println("Total transactions        : " + totalTransactions);
        System.out.printf("Total revenue             : $%.2f%n", totalRevenue);

        if (bestSellingId != null) {
            System.out.println("Best-selling product      : " + productNameMap.get(bestSellingId)
                    + " (" + maxQuantity + " units sold)");
        }

        if (highestTransaction != null) {
            System.out.printf("Highest value transaction : %s — %s ($%.2f)%n",
                    highestTransaction.getTransactionId(),
                    highestTransaction.getProductName(),
                    highestTransaction.getTotalAmount());
        }

        System.out.println("=============================================");
    }

    public void lowStockAlert() {
        System.out.println("\n========== Low Stock Alert ==========");

        List<Product> lowStock = new ArrayList<>();
        for (Product p : products) {
            if (p.getQuantityInStock() <= 5) {
                lowStock.add(p);
            }
        }

        if (lowStock.isEmpty()) {
            System.out.println("All products are sufficiently stocked.");
            System.out.println("======================================");
            return;
        }

        System.out.println("Products with stock <= 5:");

        String format = "| %-10s | %-20s | %-15s | %7s |%n";
        String separator = "+------------+----------------------+-----------------+---------+";

        System.out.println(separator);
        System.out.printf(format, "Product ID", "Name", "Category", "Stock");
        System.out.println(separator);
        for (Product p : lowStock) {
            System.out.printf(format,
                    p.getProductId(),
                    truncate(p.getProductName(), 20),
                    truncate(p.getCategory(), 15),
                    String.valueOf(p.getQuantityInStock()));
        }
        System.out.println(separator);

        System.out.println("======================================");
    }

    private String truncate(String str, int maxLen) {
        if (str.length() > maxLen) {
            return str.substring(0, maxLen - 3) + "...";
        }
        return str;
    }
}
