# TechVault — Computer & IT Superstore

TechVault is a Java Swing desktop application for managing a computer and IT retail store. The project demonstrates object-oriented programming, custom data structures, file handling, and a graphical user interface.

## Features

- Product catalogue with categories, brands, models, and pricing
- Inventory and stock-level management
- Sales workflow and receipt generation
- Customer and supplier management
- Supplier purchase records that update stock
- CSV-based local data storage
- Custom queue implementation (FIFO)
- Sample product data for demonstration

## Technology

- Java (JDK 11 or later)
- Java Swing / AWT
- CSV file persistence
- No external libraries required

## Project Structure

```
TechVault-v2/
├── src/
│   └── techvault/
│       ├── App.java
│       ├── Main.java
│       ├── data/
│       ├── ds/
│       ├── model/
│       ├── service/
│       ├── storage/
│       └── ui/
├── data/       # Created locally when the application runs
└── images/     # Product photos can be stored here
```

## Run on Windows

Open PowerShell in the project folder and compile:

```powershell
New-Item -ItemType Directory -Force out
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out techvault.App
```

To run the Phase 1 console demonstration instead:

```powershell
java -cp out techvault.Main
```

On macOS/Linux, compile with:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out techvault.App
```

## Data

The application stores its working data locally in CSV files. Sample prices and products are demonstration data, not live market listings. Back up the generated data files before moving or reinstalling the application.

## Notes

- JDK 11 or newer is recommended.
- Compile from the project root so relative data paths resolve correctly.
- Product images are optional and can be placed in the `images/` directory.

## Project

Created as an academic software project to practise Java, data structures, and desktop application development.
