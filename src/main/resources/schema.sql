CREATE DATABASE IF NOT EXISTS finance_tracker;
USE finance_tracker;
CREATE TABLE IF NOT EXISTS transactions (
  id INT PRIMARY KEY AUTO_INCREMENT,
  type ENUM('INCOME','EXPENSE') NOT NULL,
  category VARCHAR(60) NOT NULL,
  amount DECIMAL(12,2) NOT NULL,
  description VARCHAR(255),
  transaction_date DATE NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- Optional sample data:
INSERT INTO transactions(type,category,amount,description,transaction_date) VALUES
('INCOME','Salary',30000.00,'Monthly salary','2026-12-01'),
('EXPENSE','Food',2500.00,'Groceries and meals','2026-12-05'),
('EXPENSE','Travel',1200.00,'Local commute','2026-12-10');
