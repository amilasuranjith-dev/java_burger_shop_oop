# 🍔 iHungry Burger Shop Management System

A console-based Java application designed to manage burger orders, customer details, and sales tracking using Object-Oriented Programming (OOP) principles.

## 📋 Description

**iHungry Burger Shop** is a CLI (Command Line Interface) tool that allows shop operators to efficiently handle the lifecycle of a burger order. From placing an order to tracking delivery status and identifying loyal customers, this system handles data storage using in-memory arrays and custom objects.

This project demonstrates the use of Java classes, objects, array manipulation, input validation, and algorithm logic (sorting/searching) without the need for an external database.

## ✨ Features

* **📝 Place Order:**
    * Automatic Order ID generation (e.g., B0001, B0002).
    * Customer validation (Supports Sri Lankan mobile number formats).
    * Calculates total order value based on quantity.
* **🏆 Search Best Customer:**
    * Analyzes order history to find customers with the highest volume of *delivered* orders.
    * Sorts and displays customers in descending order of purchase volume.
* **🔍 Search Functionality:**
    * **Search Order:** Retrieve full details (Status, Value, Quantity) using the Order ID.
    * **Search Customer:** View a specific customer's order history and total spend.
* **📊 View Orders:**
    * Filter orders by status:
        * Delivered
        * Preparing
        * Cancelled
    * View all orders in a formatted table.
* **✏️ Update Details:**
    * Modify order quantity.
    * Update order status (Preparing -> Delivered/Cancelled).
    * *Note: Delivered or Cancelled orders are locked from further updates.*
* **Validations:**
    * Ensures phone numbers start with valid prefixes (077, 071, 070, etc.) and are 10 digits long.
    * Prevents invalid menu inputs.

## 🛠️ Technologies Used

* **Language:** Java
* **Concepts:** OOP (Classes, Objects, Encapsulation), Arrays, String Manipulation, Control Structures, ASCII Art.

## 🚀 Getting Started

### Prerequisites

* Java Development Kit (JDK) 8 or higher installed on your machine.

### Installation & Run

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/yourusername/iHungry-Burger-Shop.git](https://github.com/yourusername/iHungry-Burger-Shop.git)
    ```
2.  **Navigate to the directory:**
    ```bash
    cd iHungry-Burger-Shop
    ```
3.  **Compile the Java file:**
    ```bash
    javac BurgerShopOOP.java
    ```
4.  **Run the application:**
    ```bash
    java BurgerShopOOP
    ```

## 📂 Project Structure

The project consists of a single source file `BurgerShopOOP.java` containing two classes:

1.  **`class Burger`**:
    * A POJO (Plain Old Java Object) representing an order.
    * **Attributes:** `orderId`, `customerId`, `customerName`, `quantity`, `orderStatus`.
    * **Constants:** `BURGERPRICE` (500.0), Status flags (`PREPARING`, `DELIVERED`, `CANCEL`).
    
2.  **`class BurgerShopOOP`**:
    * Contains the `main` method and the application loop.
    * Manages the static `burgerArray` database.
    * Handles all business logic (Sorting, Searching, Input/Output).

## 🖥️ Usage

When you run the application, you will be greeted with the main menu:

```text
=======================================================================
|                            iHungry Burger                           |
=======================================================================

[1] Place Order          [2] Search Best Customer
[3] Search Order         [4] Search Customer
[5] View Orders          [6] Update Order Details
[7] Exit
