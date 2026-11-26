# Project Sisyphus — Auto Parts Inventory Manager

A Java desktop and console inventory management application for automotive parts, built with **MVC architecture** and **pluggable persistence** through a shared repository interface.

## Key Features

- **Full CRUD operations** for automotive parts (`Pieza`): create, read, update, delete, and stock management.
- **Search & Filtering:** Search by name, SKU reference, brand, compatible vehicle model, or category (`Categoria`).
- **Decoupled Persistence (`IModelo`):** Easily switch between three storage backends without changing the controller or UI:
  - `ModeloDB` — Embedded **Apache Derby** database via **JDBC** (`PreparedStatement`, auto-initialized schema, centralized ORM mapping).
  - `ModeloFichero` — Binary file serialization (`ObjectOutputStream` / `ObjectInputStream`).
  - `ModeloMockUp` — In-memory mock dataset for fast testing and development.
- **Dual Interface:** Swing desktop GUI (`Main`) and interactive CLI (`MainConsola`).

## Tech Stack

- **Language:** Java 21 (Maven)
- **Database:** Apache Derby (Embedded) + JDBC
- **UI:** Java Swing & CLI
- **Testing:** JUnit 5 (`ControladorTest` using `ModeloMockUp`)
- **Build Tool:** Apache Maven

## Architecture

```text
src/main/java/gestorAutopartes/
├── Main.java               # Swing GUI entry point
├── MainConsola.java        # Console CLI entry point
├── controlador/
│   └── Controlador.java    # MVC Controller mediating between Views and IModelo
├── modelo/
│   ├── IModelo.java        # Persistence contract (Repository/DAO interface)
│   ├── ModeloDB.java       # JDBC + Apache Derby implementation
│   ├── ModeloFichero.java  # Binary file implementation
│   ├── ModeloMockUp.java   # In-memory implementation
│   ├── Pieza.java          # Domain entity
│   └── Categoria.java      # Part categories enum
└── vistas/
    ├── VentanaPrincipal.java  # Main Swing window
    └── DialogoPieza.java      # Add/Edit part dialog
```

## Getting Started

### Prerequisites
- **JDK 21** (or compatible)
- **Apache Maven 3.8+**

### Build & Run
```bash
# Compile the project
mvn clean compile

# Run tests
mvn test
```

You can launch the Swing GUI from your IDE by running `gestorAutopartes.Main`, or the console version by running `gestorAutopartes.MainConsola`.

## Author
**David Espinal** — DAM (Multiplatform Application Development) Student
