package com.finance;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    public void add(Transaction t) throws SQLException {
        String sql="INSERT INTO transactions(type,category,amount,description,transaction_date) VALUES(?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setString(1,t.getType()); p.setString(2,t.getCategory()); p.setBigDecimal(3,t.getAmount());
            p.setString(4,t.getDescription()); p.setDate(5,Date.valueOf(t.getTransactionDate())); p.executeUpdate();
        }
    }
    public List<Transaction> findAll() throws SQLException {
        List<Transaction> list=new ArrayList<>();
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM transactions ORDER BY transaction_date DESC,id DESC"); ResultSet r=p.executeQuery()) {
            while(r.next()) list.add(map(r));
        } return list;
    }
    public boolean update(Transaction t) throws SQLException {
        String sql="UPDATE transactions SET type=?,category=?,amount=?,description=?,transaction_date=? WHERE id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setString(1,t.getType()); p.setString(2,t.getCategory()); p.setBigDecimal(3,t.getAmount());
            p.setString(4,t.getDescription()); p.setDate(5,Date.valueOf(t.getTransactionDate())); p.setInt(6,t.getId());
            return p.executeUpdate()>0;
        }
    }
    public boolean delete(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("DELETE FROM transactions WHERE id=?")) {
            p.setInt(1,id); return p.executeUpdate()>0;
        }
    }
    public List<Transaction> findByMonth(int year,int month) throws SQLException {
        List<Transaction> list=new ArrayList<>();
        String sql="SELECT * FROM transactions WHERE YEAR(transaction_date)=? AND MONTH(transaction_date)=? ORDER BY transaction_date";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setInt(1,year); p.setInt(2,month);
            try(ResultSet r=p.executeQuery()){while(r.next()) list.add(map(r));}
        } return list;
    }
    private Transaction map(ResultSet r) throws SQLException {
        return new Transaction(r.getInt("id"),r.getString("type"),r.getString("category"),r.getBigDecimal("amount"),
                r.getString("description"),r.getDate("transaction_date").toLocalDate());
    }
}
