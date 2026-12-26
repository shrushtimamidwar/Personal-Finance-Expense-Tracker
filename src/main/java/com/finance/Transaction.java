package com.finance;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private int id;
    private String type, category, description;
    private BigDecimal amount;
    private LocalDate transactionDate;

    public Transaction(int id, String type, String category, BigDecimal amount, String description, LocalDate transactionDate) {
        this.id=id; this.type=type; this.category=category; this.amount=amount; this.description=description; this.transactionDate=transactionDate;
    }
    public Transaction(String type, String category, BigDecimal amount, String description, LocalDate transactionDate) {
        this(0,type,category,amount,description,transactionDate);
    }
    public int getId(){return id;} public String getType(){return type;} public String getCategory(){return category;}
    public BigDecimal getAmount(){return amount;} public String getDescription(){return description;}
    public LocalDate getTransactionDate(){return transactionDate;}
    public void setId(int v){id=v;} public void setType(String v){type=v;} public void setCategory(String v){category=v;}
    public void setAmount(BigDecimal v){amount=v;} public void setDescription(String v){description=v;}
    public void setTransactionDate(LocalDate v){transactionDate=v;}
    @Override public String toString() {
        return String.format("%-4d | %-7s | %-15s | %10s | %-12s | %s",id,type,category,amount.toPlainString(),transactionDate,description);
    }
}
