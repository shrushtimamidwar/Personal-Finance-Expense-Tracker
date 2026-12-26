package com.finance;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in=new Scanner(System.in);
    private static final FinanceService service=new FinanceService();
    public static void main(String[] args) {
        System.out.println("=== PERSONAL FINANCE & EXPENSE TRACKER ===");
        while(true) {
            System.out.println("\n1.Add transaction  2.View transactions  3.Update transaction  4.Delete transaction  5.Monthly report  6.Exit");
            try {
                int choice=Integer.parseInt(read("Choose: "));
                switch(choice) {
                    case 1 -> { service.addTransaction(readTransaction(0)); System.out.println("Transaction added."); }
                    case 2 -> show(service.getAllTransactions());
                    case 3 -> { int id=Integer.parseInt(read("Transaction ID: ")); System.out.println(service.updateTransaction(readTransaction(id))?"Updated.":"ID not found."); }
                    case 4 -> { int id=Integer.parseInt(read("Transaction ID: ")); System.out.println(service.deleteTransaction(id)?"Deleted.":"ID not found."); }
                    case 5 -> monthlyReport();
                    case 6 -> { System.out.println("Goodbye!"); return; }
                    default -> System.out.println("Choose a number from 1 to 6.");
                }
            } catch(SQLException | IllegalArgumentException ex) { System.out.println("Error: "+ex.getMessage()); }
        }
    }
    private static Transaction readTransaction(int id) {
        String type=read("Type (INCOME/EXPENSE): ").trim().toUpperCase();
        String category=read("Category (Salary/Food/Travel etc.): ").trim();
        BigDecimal amount=new BigDecimal(read("Amount: ").trim());
        String description=read("Description: ").trim();
        LocalDate date=LocalDate.parse(read("Date (YYYY-MM-DD): ").trim());
        return new Transaction(id,type,category,amount,description,date);
    }
    private static void show(List<Transaction> list) {
        if(list.isEmpty()){System.out.println("No transactions found.");return;}
        System.out.println("ID | TYPE | CATEGORY | AMOUNT | DATE | DESCRIPTION");
        list.forEach(System.out::println);
    }
    private static void monthlyReport() throws SQLException {
        int year=Integer.parseInt(read("Year: ")), month=Integer.parseInt(read("Month (1-12): "));
        if(month<1 || month>12) throw new IllegalArgumentException("Month must be 1-12.");
        FinanceService.MonthlyReport r=service.getMonthlyReport(year,month);
        System.out.println("\nMONTHLY REPORT: "+year+"-"+String.format("%02d",month));
        System.out.println("Income   : "+r.income());
        System.out.println("Expenses : "+r.expenses());
        System.out.println("Savings  : "+r.savings());
        System.out.println("Transactions:");
        show(service.getMonthlyTransactions(year,month));
    }
    private static String read(String prompt){System.out.print(prompt);return in.nextLine();}
}
