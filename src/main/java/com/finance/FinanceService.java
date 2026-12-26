package com.finance;
import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

public class FinanceService {
    private final TransactionDAO dao=new TransactionDAO();
    public void addTransaction(Transaction t) throws SQLException { validate(t); dao.add(t); }
    public List<Transaction> getAllTransactions() throws SQLException { return dao.findAll(); }
    public boolean updateTransaction(Transaction t) throws SQLException { validate(t); return dao.update(t); }
    public boolean deleteTransaction(int id) throws SQLException {
        if(id<=0) throw new IllegalArgumentException("ID must be positive.");
        return dao.delete(id);
    }
    public List<Transaction> getMonthlyTransactions(int year,int month) throws SQLException { return dao.findByMonth(year,month); }
    public MonthlyReport getMonthlyReport(int year,int month) throws SQLException {
        String sql="SELECT COALESCE(SUM(CASE WHEN type='INCOME' THEN amount ELSE 0 END),0) AS income, " +
                   "COALESCE(SUM(CASE WHEN type='EXPENSE' THEN amount ELSE 0 END),0) AS expenses " +
                   "FROM transactions WHERE YEAR(transaction_date)=? AND MONTH(transaction_date)=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setInt(1,year); p.setInt(2,month);
            try(ResultSet r=p.executeQuery()) {
                r.next(); BigDecimal income=r.getBigDecimal("income"), expenses=r.getBigDecimal("expenses");
                return new MonthlyReport(income,expenses,income.subtract(expenses));
            }
        }
    }
    private void validate(Transaction t) {
        if(t==null) throw new IllegalArgumentException("Transaction is required.");
        if(!"INCOME".equals(t.getType()) && !"EXPENSE".equals(t.getType())) throw new IllegalArgumentException("Type must be INCOME or EXPENSE.");
        if(t.getCategory()==null || t.getCategory().isBlank()) throw new IllegalArgumentException("Category cannot be empty.");
        if(t.getAmount()==null || t.getAmount().compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("Amount must be greater than zero.");
        if(t.getTransactionDate()==null) throw new IllegalArgumentException("Date is required.");
    }
    public record MonthlyReport(BigDecimal income,BigDecimal expenses,BigDecimal savings) {}
}
