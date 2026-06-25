package main;

import manager.InventoryManager;
import manager.SalesManager;
import model.Product;
import model.Transaction;
import report.ReportGenerator;
import util.FileHandler;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        FileHandler.initializeFiles();

        List<Product> products = FileHandler.loadProducts();
        List<Transaction> transactions = FileHandler.loadTransactions();

        System.out.println("Loaded " + products.size() + " products and "
                + transactions.size() + " transactions.");

        InventoryManager inventoryManager = new InventoryManager(products);
        SalesManager salesManager = new SalesManager(transactions, inventoryManager);
        ReportGenerator reportGenerator = new ReportGenerator(products, transactions);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        inventoryManager.addProduct(scanner);
                        break;
                    case 2:
                        inventoryManager.viewAllProducts();
                        break;
                    case 3:
                        inventoryManager.searchProduct(scanner);
                        break;
                    case 4:
                        inventoryManager.updateProduct(scanner);
                        break;
                    case 5:
                        inventoryManager.deleteProduct(scanner);
                        break;
                    case 6:
                        salesManager.recordSale(scanner);
                        break;
                    case 7:
                        salesManager.viewAllTransactions();
                        break;
                    case 8:
                        reportGenerator.inventorySummary();
                        break;
                    case 9:
                        reportGenerator.salesSummary();
                        break;
                    case 10:
                        reportGenerator.lowStockAlert();
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please enter a number between 0 and 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 0 and 10.");
            }
        }

        FileHandler.saveAllProducts(products);
        System.out.println("\nAll data saved. Goodbye!");
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n===== StockTrack - Inventory & Sales Management =====");
        System.out.println("1.  Add Product");
        System.out.println("2.  View All Products");
        System.out.println("3.  Search Product");
        System.out.println("4.  Update Product");
        System.out.println("5.  Delete Product");
        System.out.println("6.  Record a Sale");
        System.out.println("7.  View All Transactions");
        System.out.println("8.  Inventory Summary Report");
        System.out.println("9.  Sales Summary Report");
        System.out.println("10. Low Stock Alert");
        System.out.println("0.  Exit");
        System.out.println("=====================================================");
        System.out.print("Enter your choice: ");
    }
}
