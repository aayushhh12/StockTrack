package manager;

import model.Product;
import util.FileHandler;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InventoryManager {

    private List<Product> products;

    public InventoryManager(List<Product> products) {
        this.products = products;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Scanner scanner) {
        System.out.println("\n--- Add New Product ---");

        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Product name cannot be empty.");
            return;
        }

        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) {
            System.out.println("Error: Category cannot be empty.");
            return;
        }

        double price;
        try {
            System.out.print("Enter price: ");
            price = Double.parseDouble(scanner.nextLine().trim());
            if (price <= 0) {
                System.out.println("Error: Price must be greater than zero.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid price. Please enter a numeric value.");
            return;
        }

        int quantity;
        try {
            System.out.print("Enter quantity in stock: ");
            quantity = Integer.parseInt(scanner.nextLine().trim());
            if (quantity < 0) {
                System.out.println("Error: Quantity cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid quantity. Please enter a whole number.");
            return;
        }

        String productId = generateProductId();
        String addedDate = LocalDate.now().toString();

        Product product = new Product(productId, name, category, price, quantity, addedDate);
        products.add(product);
        FileHandler.saveAllProducts(products);
        System.out.println("Product added successfully: " + productId + " — " + name);
    }

    public void viewAllProducts() {
        System.out.println("\n--- All Products ---");
        if (products.isEmpty()) {
            System.out.println("The inventory is empty. No products to display.");
            return;
        }
        printProductTable(products);
    }

    public void searchProduct(Scanner scanner) {
        System.out.println("\n--- Search Product ---");
        System.out.print("Enter product ID or name to search: ");
        String query = scanner.nextLine().trim();
        if (query.isEmpty()) {
            System.out.println("Error: Search query cannot be empty.");
            return;
        }

        List<Product> results = new ArrayList<>();
        for (Product p : products) {
            if (p.getProductId().equalsIgnoreCase(query)
                    || p.getProductName().toLowerCase().contains(query.toLowerCase())) {
                results.add(p);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No products found matching: " + query);
        } else {
            System.out.println("Found " + results.size() + " result(s):");
            printProductTable(results);
        }
    }

    public void updateProduct(Scanner scanner) {
        System.out.println("\n--- Update Product ---");
        System.out.print("Enter product ID to update: ");
        String productId = scanner.nextLine().trim();
        if (productId.isEmpty()) {
            System.out.println("Error: Product ID cannot be empty.");
            return;
        }

        Product product = findProductById(productId);
        if (product == null) {
            System.out.println("Error: Product not found with ID: " + productId);
            return;
        }

        System.out.println("Current product details:");
        System.out.println(product);
        System.out.println("(Press Enter to keep current value)");

        System.out.print("New product name [" + product.getProductName() + "]: ");
        String nameInput = scanner.nextLine().trim();

        System.out.print("New category [" + product.getCategory() + "]: ");
        String categoryInput = scanner.nextLine().trim();

        System.out.print("New price [" + String.format("%.2f", product.getPrice()) + "]: ");
        String priceInput = scanner.nextLine().trim();

        System.out.print("New quantity in stock [" + product.getQuantityInStock() + "]: ");
        String qtyInput = scanner.nextLine().trim();

        String newName = nameInput.isEmpty() ? product.getProductName() : nameInput;
        String newCategory = categoryInput.isEmpty() ? product.getCategory() : categoryInput;

        double newPrice = product.getPrice();
        if (!priceInput.isEmpty()) {
            try {
                newPrice = Double.parseDouble(priceInput);
                if (newPrice <= 0) {
                    System.out.println("Error: Price must be greater than zero. Update cancelled.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid price. Update cancelled.");
                return;
            }
        }

        int newQuantity = product.getQuantityInStock();
        if (!qtyInput.isEmpty()) {
            try {
                newQuantity = Integer.parseInt(qtyInput);
                if (newQuantity < 0) {
                    System.out.println("Error: Quantity cannot be negative. Update cancelled.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid quantity. Update cancelled.");
                return;
            }
        }

        product.setProductName(newName);
        product.setCategory(newCategory);
        product.setPrice(newPrice);
        product.setQuantityInStock(newQuantity);

        FileHandler.saveAllProducts(products);
        System.out.println("Product " + productId + " updated successfully.");
    }

    public void deleteProduct(Scanner scanner) {
        System.out.println("\n--- Delete Product ---");
        System.out.print("Enter product ID to delete: ");
        String productId = scanner.nextLine().trim();
        if (productId.isEmpty()) {
            System.out.println("Error: Product ID cannot be empty.");
            return;
        }

        Product product = findProductById(productId);
        if (product == null) {
            System.out.println("Error: Product not found with ID: " + productId);
            return;
        }

        System.out.println("Product to delete: " + product.getProductId() + " — " + product.getProductName());
        System.out.print("Are you sure you want to delete this product? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            products.remove(product);
            FileHandler.saveAllProducts(products);
            System.out.println("Product " + productId + " deleted successfully.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    public Product findProductById(String productId) {
        for (Product p : products) {
            if (p.getProductId().equalsIgnoreCase(productId)) {
                return p;
            }
        }
        return null;
    }

    private String generateProductId() {
        int maxId = 0;
        for (Product p : products) {
            String id = p.getProductId();
            if (id.startsWith("PRD-")) {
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
        return String.format("PRD-%03d", maxId + 1);
    }

    private void printProductTable(List<Product> productList) {
        String format = "| %-10s | %-20s | %-15s | %10s | %7s | %-12s |%n";
        String separator = "+------------+----------------------+-----------------+------------+---------+--------------+";

        System.out.println(separator);
        System.out.printf(format, "Product ID", "Name", "Category", "Price", "Stock", "Date Added");
        System.out.println(separator);
        for (Product p : productList) {
            System.out.printf(format,
                    p.getProductId(),
                    truncate(p.getProductName(), 20),
                    truncate(p.getCategory(), 15),
                    String.format("$%.2f", p.getPrice()),
                    String.valueOf(p.getQuantityInStock()),
                    p.getAddedDate());
        }
        System.out.println(separator);
    }

    private String truncate(String str, int maxLen) {
        if (str.length() > maxLen) {
            return str.substring(0, maxLen - 3) + "...";
        }
        return str;
    }
}
