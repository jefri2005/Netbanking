package com.project.Netbanking.repository;

import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.Netbanking.entity.DailyReport;
import com.project.Netbanking.entity.Transaction;
@Repository
public class TransactionRepository {
	@Autowired
	private DataSource dataSource;
	public boolean getSavetransaction( Transaction transaction) {
		String sql = "INSERT INTO transaction (account_number, transaction_type, amount, transaction_date,payment_method,transaction_status,failure_reason) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, transaction.getAccountnumber());
            ps.setString(2, transaction.getTransactionType());
            ps.setDouble(3, transaction.getAmount());
            ps.setObject(4, transaction.getTransactiondate());
            ps.setString(5, transaction.getPaymentmethod());
            ps.setString(6,transaction.getTransactionstatus());
            ps.setString(7, transaction.getFailurereason());
            int rows = ps.executeUpdate();
            return rows > 0;  
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
	public List<Transaction> getTransactions(long accountNumber) {
	    List<Transaction> list = new ArrayList<>();
	    String sql = "SELECT * FROM transaction WHERE account_number=? ORDER BY transaction_date DESC";
	    try (Connection con = dataSource.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setLong(1, accountNumber);
	        ResultSet rs = ps.executeQuery();
	        while(rs.next()) {
	            Transaction t = new Transaction();

	            t.setTransactionid(rs.getInt("transaction_id"));
	            t.setAccountnumber(rs.getLong("account_number"));
	            t.setTransactionType(rs.getString("transaction_type"));
	            t.setAmount(rs.getDouble("amount"));
	            t.setTransactiondate(rs.getTimestamp("transaction_date").toLocalDateTime());
	           t.setPaymentmethod(rs.getString("payment_method"));
	           t.setTransactionstatus(rs.getString("transaction_type"));
	           t.setFailurereason(rs.getString("failure_reason"));
	            list.add(t);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	public List<Transaction> getAllTransactions() {
	    List<Transaction> transactions = new ArrayList<>();
	    String sql = "SELECT * FROM transaction";
	    try (Connection con = dataSource.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Transaction transaction = new Transaction();
	            transaction.setTransactionid(rs.getInt("transaction_id"));
	            transaction.setAccountnumber(rs.getLong("account_number"));
	            transaction.setTransactionType(rs.getString("transaction_type"));
	            transaction.setAmount(rs.getDouble("amount"));
	            transaction.setTransactiondate(rs.getTimestamp("transaction_date").toLocalDateTime());
	            transaction.setPaymentmethod(rs.getString("payment_method"));
	            transaction.setTransactionstatus(rs.getString("transaction_type"));
	            transaction.setFailurereason(rs.getString("failure_reason"));
	            transactions.add(transaction);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return transactions;
	}
public List<Transaction> getAlltransactionbypaymentmethod(String paymentmethod){
	List<Transaction> transactions = new ArrayList<>();
	String sql= "SELECT * FROM transaction WHERE payment_method = ?";
	 try (Connection con = dataSource.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1,paymentmethod);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	 Transaction t1 = new Transaction();
	        	 t1.setTransactionid(rs.getInt("transaction_id"));
	        	 t1.setAccountnumber(rs.getLong("account_number"));
	        	 t1.setTransactionType(rs.getString("transaction_type"));
	        	 t1.setAmount(rs.getDouble("amount"));
	        	 t1.setTransactiondate(rs.getTimestamp("transaction_date").toLocalDateTime());
	        	 t1.setPaymentmethod(rs.getString("payment_method"));
	        	 t1.setTransactionstatus(rs.getString("transaction_type"));
	        	 t1.setFailurereason(rs.getString("failure_reason"));
		            transactions.add(t1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return transactions;
}		
public DailyReport getDailyReport() {
    DailyReport report = new DailyReport();
    String sql =
        "SELECT " +"COUNT(*) AS total_transaction, " +"COALESCE(SUM(CASE WHEN transaction_type = 'DEPOSIT' THEN amount ELSE 0 END), 0) AS total_deposit, " +"COALESCE(SUM(CASE WHEN transaction_type = 'WITHDRAW' THEN amount ELSE 0 END), 0) AS total_withdrawals, " +"COALESCE(SUM(CASE WHEN transaction_type = 'TRANSFER' THEN amount ELSE 0 END), 0) AS total_transfer " +"FROM transaction " +"WHERE DATE(transaction_date) = CURDATE()";
    try (Connection con = dataSource.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {	
            report.setTransactiondate(java.time.LocalDate.now());
            report.setTotaltransaction(rs.getInt("total_transaction"));
            report.setTotaldeposit(rs.getDouble("total_deposit"));
            report.setTotalwithdrawals(rs.getDouble("total_withdrawals"));
            report.setTotaltransfer(rs.getDouble("total_transfer"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return report;
	}
	public List<Transaction> getTransactionsByTransactionType(String transactionType) {
	    List<Transaction> transactions = new ArrayList<>();
	    String sql = "SELECT * FROM transaction " +"WHERE transaction_type = ? " +"ORDER BY transaction_date DESC";
	    try (
	        Connection con = dataSource.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql)
	    ) {

	        ps.setString(1, transactionType);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Transaction transaction = new Transaction();
	            transaction.setTransactionid(rs.getInt("transaction_id"));
	            transaction.setAccountnumber(rs.getLong("account_number"));
	            transaction.setTransactionType(rs.getString("transaction_type"));
	            transaction.setAmount(rs.getDouble("amount"));
	            transaction.setTransactiondate(rs.getTimestamp("transaction_date").toLocalDateTime());
	            transaction.setPaymentmethod(rs.getString("payment_method"));
	            transaction.setTransactionstatus(rs.getString("transaction_type"));
	            transaction.setFailurereason(rs.getString("failure_reason"));	     
	            transactions.add(transaction);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return transactions;
	}
	public List<Transaction> getFailedTransactions() {
		 List<Transaction> transactions1 = new ArrayList<>();
		 String sql = "SELECT * FROM transaction " +"WHERE transaction_status = ? " +"ORDER BY transaction_date DESC";
		 try (
			        Connection con = dataSource.getConnection();
			        PreparedStatement ps = con.prepareStatement(sql)
			    ) {
			 ps.setString(1, "FAILED");
		        try (ResultSet rs = ps.executeQuery()) {
		            while (rs.next()) {
		                Transaction transaction = new Transaction();
		                transaction.setTransactionid(rs.getInt("transaction_id"));
		                transaction.setAccountnumber(rs.getLong("account_number"));
		                transaction.setTransactionType(rs.getString("transaction_type"));
		                transaction.setAmount(rs.getDouble("amount"));
		                transaction.setTransactiondate(rs.getTimestamp("transaction_date").toLocalDateTime());
		                transaction.setPaymentmethod(rs.getString("payment_method"));
		                transaction.setTransactionstatus(rs.getString("transaction_status"));
		                transaction.setFailurereason(rs.getString("failure_reason"));
		                transactions1.add(transaction);
		            }
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return transactions1;
		}
			
	}
		


