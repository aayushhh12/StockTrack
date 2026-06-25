package model;

/**
 * Represents a single sales transaction.
 * - transactionId: unique auto-generated identifier (format TXN-XXX)
 * - productId: references the product that was sold
 * - productName: name of the product at the time of sale
 * - quantitySold: number of units sold in this transaction
 * - totalAmount: computed as price × quantitySold
 * - transactionDate: date the sale was recorded (yyyy-MM-dd)
 */
public class Transaction {

    private String transactionId;
    private String productId;
    private String productName;
    private int quantitySold;
    private double totalAmount;
    private String transactionDate;

    public Transaction(String transactionId, String productId, String productName,
                       int quantitySold, double totalAmount, String transactionDate) {
        this.transactionId = transactionId;
        this.productId = productId;
        this.productName = productName;
        this.quantitySold = quantitySold;
        this.totalAmount = totalAmount;
        this.transactionDate = transactionDate;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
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

    public int getQuantitySold() {
        return quantitySold;
    }

    public void setQuantitySold(int quantitySold) {
        this.quantitySold = quantitySold;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    @Override
    public String toString() {
        return String.format("Transaction[id=%s, productId=%s, product=%s, qty=%d, amount=%.2f, date=%s]",
                transactionId, productId, productName, quantitySold, totalAmount, transactionDate);
    }
}
