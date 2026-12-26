# Personal Finance & Expense Tracker

A Java console application to record income and expenses, organize transactions by category, and calculate monthly financial summaries.

## Stack
Java 17, OOP, JDBC, MySQL, SQL, Maven.

## Requirements
- JDK 17+
- MySQL Server / MySQL Workbench
- Maven
- IntelliJ IDEA, Eclipse or VS Code with Java extensions

## Setup
1. Start MySQL Server.
2. Run `src/main/resources/schema.sql` in MySQL Workbench. The sample INSERT statements are optional; remove them if you want an empty table.
3. In `DBConnection.java`, set your MySQL username. Set the `FINANCE_DB_PASSWORD` environment variable to your MySQL password (or replace the fallback `your_password`).
4. Open this folder as a Maven project in your IDE and allow Maven to download dependencies.
5. Run `com.finance.Main`.

From a terminal, compile with `mvn clean compile`. Run from your IDE, or configure the Maven Exec plugin to launch `com.finance.Main`.

## Menu
1. Add income/expense
2. View all transactions
3. Update a transaction by ID
4. Delete a transaction by ID
5. Monthly report (income, expenses, savings, and that month's transactions)
6. Exit

Enter dates as `YYYY-MM-DD`. Transaction type must be `INCOME` or `EXPENSE`.

## Structure
- `Main.java`: console menu and user input.
- `Transaction.java`: transaction model (encapsulated fields).
- `DBConnection.java`: JDBC connection.
- `TransactionDAO.java`: SQL CRUD and month-filter queries.
- `FinanceService.java`: validation and monthly calculations.
- `schema.sql`: database and table creation.

## Concepts demonstrated
- Encapsulation through private fields and getters/setters.
- Separation of concerns: UI, service/business logic, data access, and model.
- JDBC `Connection`, `PreparedStatement`, and `ResultSet`.
- Prepared statements for parameterized database operations.
- SQL `SUM`, `CASE`, `COALESCE`, `YEAR`, and `MONTH` for monthly totals.

This is a local console-based learning project. Use fictional/sample financial data while testing.
