# Task -03: Inventory with Collections

## Description

A simple Java-based Inventory Management System that stores and manages inventory items using the Java Collections Framework (JCF).

The program allows users to add items, display inventory, sort items by different attributes, and generate a low-stock report.

## Features

- Add inventory items using a unique item code.
- Store items using HashMap.
- Display all inventory items.
- Sort items by name.
- Sort items by price.
- Sort items by quantity.
- Generate a low-stock report for items with quantity less than 5.
- Menu-driven interface.

## Technologies Used

- Java
- Java Collections Framework (JCF)
- Java Standard Library

## Concepts Used

- Object-Oriented Programming (OOP)
- Classes and Objects
- Constructors
- Encapsulation
- Collections and Sorting

## Collection Classes Used

- **HashMap:** Stores inventory items using item codes as keys.
- **ArrayList:** Temporarily stores items for sorting.
- **Comparator:** Sorts items by name, price, and quantity.
- **Scanner:** Takes user input.

## Project Structure

```text
Inventory/
├── Item.java
├── Inventory.java
└── Main.java
```

## How to Run

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_LINK
```

2. Open the project folder in VS Code or any Java IDE.

3. Open the terminal in the project folder.

4. Compile the Java files:

```bash
javac *.java
```

5. Run the program:

```bash
java Main
```
