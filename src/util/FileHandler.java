package util;

import model.Product;
import model.Transaction;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String PRODUCTS_FILE = "products.csv";
    private static final String TRANSACTIONS_FILE = "transactions.csv";
    private static final String PRODUCTS_HEADER =
            "productId,productName,category,price,quantityInStock,addedDate";
    private static final String TRANSACTIONS_HEADER =
            "transactionId,productId,productName,quantitySold,totalAmount,transactionDate";

    public static void initializeFiles() {
        createFileIfNotExists(PRODUCTS_FILE, PRODUCTS_HEADER);
        createFileIfNotExists(TRANSACTIONS_FILE, TRANSACTIONS_HEADER);
    }

    private static void createFileIfNotExists(String filePath, String header) {
        File file = new File(filePath);
        if (!file.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                writer.println(header);
                System.out.println("Created file: " + filePath);
            } catch (IOException e) {
                System.out.println("Warning: Could not create " + filePath + " — " + e.getMessage());
            }
        }
    }

    public static List<Product> loadProducts() {
        List<Product> products = new ArrayList<>();
        File file = new File(PRODUCTS_FILE);
        if (!file.exists()) {
            return products;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] fields = parseCsvLine(line);
                    if (fields.length != 6) {
                        System.out.println("Warning: Skipping malformed line " + lineNumber
                                + " in " + PRODUCTS_FILE + " (expected 6 fields, got " + fields.length + ")");
                        continue;
                    }
                    String productId = fields[0].trim();
                    String productName = fields[1].trim();
                    String category = fields[2].trim();
                    double price = Double.parseDouble(fields[3].trim());
                    int quantity = Integer.parseInt(fields[4].trim());
                    String addedDate = fields[5].trim();
                    products.add(new Product(productId, productName, category, price, quantity, addedDate));
                } catch (NumberFormatException e) {
                    System.out.println("Warning: Skipping malformed line " + lineNumber
                            + " in " + PRODUCTS_FILE + " — " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: Error reading " + PRODUCTS_FILE + " — " + e.getMessage());
        }
        return products;
    }

    public static List<Transaction> loadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        File file = new File(TRANSACTIONS_FILE);
        if (!file.exists()) {
            return transactions;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] fields = parseCsvLine(line);
                    if (fields.length != 6) {
                        System.out.println("Warning: Skipping malformed line " + lineNumber
                                + " in " + TRANSACTIONS_FILE + " (expected 6 fields, got " + fields.length + ")");
                        continue;
                    }
                    String transactionId = fields[0].trim();
                    String productId = fields[1].trim();
                    String productName = fields[2].trim();
                    int quantitySold = Integer.parseInt(fields[3].trim());
                    double totalAmount = Double.parseDouble(fields[4].trim());
                    String transactionDate = fields[5].trim();
                    transactions.add(new Transaction(transactionId, productId, productName,
                            quantitySold, totalAmount, transactionDate));
                } catch (NumberFormatException e) {
                    System.out.println("Warning: Skipping malformed line " + lineNumber
                            + " in " + TRANSACTIONS_FILE + " — " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: Error reading " + TRANSACTIONS_FILE + " — " + e.getMessage());
        }
        return transactions;
    }

    public static void saveAllProducts(List<Product> products) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PRODUCTS_FILE))) {
            writer.println(PRODUCTS_HEADER);
            for (Product p : products) {
                writer.println(productToCsv(p));
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save products to " + PRODUCTS_FILE + " — " + e.getMessage());
        }
    }

    public static void appendTransaction(Transaction t) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
            writer.println(transactionToCsv(t));
        } catch (IOException e) {
            System.out.println("Error: Could not save transaction to " + TRANSACTIONS_FILE + " — " + e.getMessage());
        }
    }

    private static String productToCsv(Product p) {
        return String.join(",",
                escapeCsv(p.getProductId()),
                escapeCsv(p.getProductName()),
                escapeCsv(p.getCategory()),
                String.format("%.2f", p.getPrice()),
                String.valueOf(p.getQuantityInStock()),
                escapeCsv(p.getAddedDate()));
    }

    private static String transactionToCsv(Transaction t) {
        return String.join(",",
                escapeCsv(t.getTransactionId()),
                escapeCsv(t.getProductId()),
                escapeCsv(t.getProductName()),
                String.valueOf(t.getQuantitySold()),
                String.format("%.2f", t.getTotalAmount()),
                escapeCsv(t.getTransactionDate()));
    }

    private static String escapeCsv(String value) {
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    private static String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(c);
                }
            } else {
                if (c == '"') {
                    inQuotes = true;
                } else if (c == ',') {
                    fields.add(current.toString());
                    current = new StringBuilder();
                } else {
                    current.append(c);
                }
            }
        }
        fields.add(current.toString());
        return fields.toArray(new String[0]);
    }
}
