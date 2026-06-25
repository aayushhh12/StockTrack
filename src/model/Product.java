package model;

/**
 * Represents a product in the store inventory.
 * - productId: unique auto-generated identifier (format PRD-XXX)
 * - productName: display name of the product
 * - category: product classification (e.g., Electronics, Furniture)
 * - price: unit selling price in dollars
 * - quantityInStock: current available stock count
 * - addedDate: date the product was first added to inventory (yyyy-MM-dd)
 */
public class Product {

    private String productId;
    private String productName;
    private String category;
    private double price;
    private int quantityInStock;
    private String addedDate;

    public Product(String productId, String productName, String category,
                   double price, int quantityInStock, String addedDate) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantityInStock = quantityInStock;
        this.addedDate = addedDate;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public String getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(String addedDate) {
        this.addedDate = addedDate;
    }

    @Override
    public String toString() {
        return String.format("Product[id=%s, name=%s, category=%s, price=%.2f, stock=%d, added=%s]",
                productId, productName, category, price, quantityInStock, addedDate);
    }
}
