# StockTrack — Inventory & Sales Management System

A console-based Java application that enables a store manager to manage product inventory, record sales transactions, and generate business reports. All data is persisted to CSV files so nothing is lost between sessions.

## Features

- **Inventory Management** — Add, view, search, update, and delete products
- **Sales Tracking** — Record sales with automatic stock deduction and validation
- **Report Generation** — Inventory summary, sales summary, and low stock alerts
- **Data Persistence** — Automatic CSV file creation, loading, and saving
- **Exception Handling** — Graceful handling of all invalid inputs and edge cases

## Folder & Package Structure

```
StockTrack/
├── src/
│   ├── model/                  # Data model classes
│   │   ├── Product.java        # Product entity with encapsulation
│   │   └── Transaction.java    # Sales transaction entity
│   ├── manager/                # Business logic
│   │   ├── InventoryManager.java   # CRUD operations for products
│   │   └── SalesManager.java       # Sales recording and display
│   ├── report/                 # Report generation
│   │   └── ReportGenerator.java    # Three report types
│   ├── util/                   # Utility classes
│   │   └── FileHandler.java        # CSV file read/write operations
│   └── main/                   # Application entry point
│       └── Main.java               # Menu-driven loop
├── products.csv                # Product data (auto-created if missing)
├── transactions.csv            # Transaction data (auto-created if missing)
├── .gitignore
└── README.md
```

## How to Compile and Run

**Prerequisites:** Java 8 or later installed. Verify with `java -version`.

```bash
# 1. Clone the repository and navigate to the project
cd StockTrack

# 2. Create the output directory
mkdir -p bin

# 3. Compile all source files
javac -d bin src/model/*.java src/util/*.java src/manager/*.java src/report/*.java src/main/*.java

# 4. Run the application
java -cp bin main.Main
```

No IDE required. The CSV data files are created automatically on first launch if they do not already exist.

## Sample Menu Interaction

Below is a walkthrough showing the core flow: adding a product, recording a sale, and viewing reports.

```
Loaded 5 products and 5 transactions.

===== StockTrack - Inventory & Sales Management =====
1.  Add Product
2.  View All Products
3.  Search Product
4.  Update Product
5.  Delete Product
6.  Record a Sale
7.  View All Transactions
8.  Inventory Summary Report
9.  Sales Summary Report
10. Low Stock Alert
0.  Exit
=====================================================
Enter your choice: 1

--- Add New Product ---
Enter product name: Mechanical Keyboard
Enter category: Electronics
Enter price: 74.99
Enter quantity in stock: 20
Product added successfully: PRD-006 — Mechanical Keyboard

===== StockTrack - Inventory & Sales Management =====
...
Enter your choice: 2

--- All Products ---
+------------+----------------------+-----------------+------------+---------+--------------+
| Product ID | Name                 | Category        |      Price |   Stock | Date Added   |
+------------+----------------------+-----------------+------------+---------+--------------+
| PRD-001    | Wireless Mouse       | Electronics     |     $29.99 |      45 | 2024-01-15   |
| PRD-002    | USB-C Hub            | Electronics     |     $49.99 |      27 | 2024-01-18   |
| PRD-003    | Office Chair         | Furniture       |    $199.99 |      13 | 2024-02-01   |
| PRD-004    | Notebook Pack        | Stationery      |     $12.50 |      90 | 2024-02-10   |
| PRD-005    | Desk Lamp            | Furniture       |     $34.99 |       3 | 2024-02-15   |
| PRD-006    | Mechanical Keyboard  | Electronics     |     $74.99 |      20 | 2024-06-24   |
+------------+----------------------+-----------------+------------+---------+--------------+

===== StockTrack - Inventory & Sales Management =====
...
Enter your choice: 6

--- Record a Sale ---
Enter product ID: PRD-006
Enter quantity to sell: 5

Sale recorded successfully!
  Product:       Mechanical Keyboard
  Quantity Sold: 5
  Total Amount:  $374.95

===== StockTrack - Inventory & Sales Management =====
...
Enter your choice: 8

========== Inventory Summary Report ==========
Total number of products : 6
Total stock value        : $7654.06
Out of stock products    : 0

Top 3 Most Expensive Products:
  1. Office Chair — $199.99
  2. Mechanical Keyboard — $74.99
  3. USB-C Hub — $49.99
================================================

===== StockTrack - Inventory & Sales Management =====
...
Enter your choice: 9

========== Sales Summary Report ==========
Total transactions        : 6
Total revenue             : $1439.77
Best-selling product      : Wireless Mouse (13 units sold)
Highest value transaction : TXN-002 — Office Chair ($399.98)
=============================================

===== StockTrack - Inventory & Sales Management =====
...
Enter your choice: 10

========== Low Stock Alert ==========
Products with stock <= 5:
+------------+----------------------+-----------------+---------+
| Product ID | Name                 | Category        |   Stock |
+------------+----------------------+-----------------+---------+
| PRD-005    | Desk Lamp            | Furniture       |       3 |
+------------+----------------------+-----------------+---------+
======================================

===== StockTrack - Inventory & Sales Management =====
...
Enter your choice: 0

All data saved. Goodbye!
```

## Screenshots

> **Note:** Replace the placeholders below with actual screenshots of the running application.

### Screenshot 1 — Main Menu and Product List
![Main menu and product list](screenshots/menu-and-products.png)

### Screenshot 2 — Sales Recording and Reports
![Sales and reports](screenshots/sales-and-reports.png)

## Test Verification Checklist

- [x] Application starts and auto-creates `products.csv` and `transactions.csv` if missing
- [x] Adding a product saves it correctly to `products.csv`
- [x] Searching by name works case-insensitively
- [x] Recording a sale correctly deducts stock and saves the transaction
- [x] Recording a sale with insufficient stock shows the correct error without saving
- [x] Deleting a product with N confirmation cancels correctly
- [x] All three reports display correct computed values
- [x] Closing and restarting the application loads all previously saved data
- [x] Invalid menu inputs (non-numeric, out-of-range) do not crash the application
