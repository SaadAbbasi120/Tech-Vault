# TechVault - Computer & IT Superstore Management System

**Course:** SW-212 Data Structures & Algorithms, Mehran University of Engineering and Technology (MUET)
**Language:** Java (Swing desktop app, no external libraries)
**Core data structure:** a **custom Queue (FIFO)** built from nodes with `front` and `rear` pointers

TechVault helps a computer shop owner manage products, stock, sales, customers, suppliers and reports,
and show products with pictures to customers.

## Why a Queue?

`CustomQueue<T>` is written by hand (`Node` + `front` + `rear` + `size`). Java's `Queue`, `LinkedList` and
`ArrayDeque` are **not** used to store any data.

| Operation | What it does | Time |
|---|---|---|
| `enqueue(item)` | add at the REAR | O(1) |
| `dequeue()` | remove from the FRONT | O(1) |
| `peek()` / `peekRear()` | look at FRONT / REAR | O(1) |
| `isEmpty()` / `size()` | state of the queue | O(1) |
| `display()` | list items FRONT to REAR | O(n) |
| `find(rule)` | first matching item | O(n) |
| `remove(rule)` | delete from the middle using only dequeue and enqueue, FIFO order kept | O(n) |

**Where it is used:** products (inventory), stock history, sales, customers, suppliers, supplier purchases,
bill lines (cart), and the **request queue** (pending and completed requests). The request queue is the true FIFO
case: the customer who asked first is served first, and a request that cannot be served yet stays at the FRONT.

## Features

- **Dashboard:** total products, stock, inventory value, today's sales, revenue, estimated profit, low and out-of-stock alerts, weekly chart, recent transactions, featured picks
- **Products:** 55 sample products in 6 categories and 36 sub-categories; add, view, update, delete; search by ID, name, brand, model; filters for category, brand, price, quality, stock; product photos
- **Showroom:** big picture, price and details to show a product to a customer
- **Stock:** add and remove stock with a reason, stock history, low-stock and out-of-stock alerts
- **Sell:** bill with several products, change quantities, discount, grand total, invoice, print receipt, stock updates automatically, sales history
- **Customers and Suppliers:** add, update, delete, search, contact details, purchase history, purchase records, products supplied
- **Queue:** animated FIFO visualization with FRONT and REAR pointers, Enqueue, Dequeue, Peek, Display, isEmpty, size, pending and completed requests
- **Featured:** Best Gaming Laptop, Best Budget Laptop, Best Office Laptop, Best Gaming PC, Best Graphics Card
- **Reports:** daily, weekly, monthly sales, best sellers, estimated profit, inventory valuation, low and out-of-stock, sales history (charts drawn with Java2D)
- **Settings:** shop details (printed on receipts), currency PKR, low-stock limit, save, backup and restore (zip)

## How to run (Java JDK 11 or newer)

**Windows:** double-click `run.bat` (compiles and starts the app). To run the tests, double-click `test.bat`.

Or in a terminal inside this folder:

```
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName     (PowerShell)
java -cp out techvault.App
java -cp out techvault.test.QueueTest
```

Mac / Linux: `./run.sh`

On the first start the app creates sample data in `data/`. Settings has "Add Demo Sales" to fill the charts.

## Make a desktop app (TechVault.exe)

Double-click `build-app.bat` (needs the JDK, which includes `jpackage`). When it finishes you get `dist\TechVault\TechVault.exe`,
a normal Windows app with its own icon that needs no command line and no Java installed on the computer where it runs.
Keep the whole `TechVault` folder together (the app stores `data` and `images` inside it). Right-click the `.exe` and choose
Send to - Desktop (create shortcut) to get a desktop icon.

## Project structure

```
src/techvault/
  ds/        Node, CustomQueue<T>            the data structure
  model/     Product, Customer, Supplier, Sale, SaleItem, Purchase, Request, StockMove, Catalog
  storage/   CSV saving and loading
  service/   InventoryService, ShopService, RequestService, FeaturedService, ReportService, Cart, Receipt, BackupService, SettingsStore
  data/      SeedData (sample products)
  ui/        Swing screens and components
  test/      QueueTest
docs/        REPORT.md, VIVA_AND_VIDEO.md
data/        CSV files (created by the app)
images/      product photos (added from the app)
```

## Notes

- Prices in the sample data are illustrative PKR values, not live market prices.
- Deleting from the middle of a queue is O(n). This is the main limitation of using a queue for inventory, and it is discussed in `docs/REPORT.md`.

<!-- Add screenshots here, for example: ![Dashboard](docs/screenshots/dashboard.png) -->
