package com.project.Netbanking.repository;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.project.Netbanking.entity.Account;
import com.project.Netbanking.entity.Admin;
import com.project.Netbanking.entity.Transaction;
import com.project.Netbanking.entity.User;

@Repository
	public class AdminRepository {

	    @Autowired
	    private DataSource dataSource;
	    public Admin login(String username, String password) {
	        String sql = "SELECT * FROM admin WHERE username=? AND password=?";
	        try (Connection con = dataSource.getConnection();
	   	         PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, username);
	            ps.setString(2, password);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                Admin admin = new Admin();
	                admin.setAdminid(rs.getInt("admin_id"));
	                admin.setUsername(rs.getString("username"));
	                admin.setPassword(rs.getString("password"));
	                return admin;
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
	    public User getCustomer(int customerId) {
	        String sql = "SELECT * FROM user WHERE customer_id = ?";
	        try (Connection con = dataSource.getConnection();
	   	         PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, customerId);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                User user = new User();
	                user.setCustomerid(rs.getInt("customer_id"));
	                user.setFullname(rs.getString("full_name"));
	                user.setEmail(rs.getString("email"));
	                user.setPhonenumber( rs.getString("phone_number"));
	                user.setUsername(rs.getString("username"));
	                user.setAddress(rs.getString("address"));
	                return user;
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
		public Account getAccount(long accountnumber) {
			 String sql = "SELECT * FROM account WHERE account_number = ?";
			 try (Connection con = dataSource.getConnection();
			         PreparedStatement ps = con.prepareStatement(sql)) {
		            ps.setLong(1, accountnumber);
		            ResultSet rs = ps.executeQuery();
		            if (rs.next()) {
		            	 Account account = new Account();
		 	            account.setAccountnumber(rs.getLong("account_number"));
		 	            account.SetCustomerid(rs.getInt("customer_id"));
		 	            account.setAccounttype(rs.getString("account_type"));
		 	            account.setBalance(rs.getDouble("balance"));
		 	            account.setAccountstatus(rs.getString("account_status"));
		 	            account.setBankname(rs.getString("bank_name"));
		 	            account.setBranch(rs.getString("branch"));
		 	            account.setIfsccode(rs.getString("ifsc_code"));
		                  account.setReconfirmaccountnumber(rs.getLong("reconfirm_accountnumber"));
		                  account.setBranchcode(rs.getString("branch_code"));
		 	            return account;
		 	        }
		 	    } catch (Exception e) {
		 	        e.printStackTrace();
		 	    }
		 	    return null;
		}
		public List<Transaction> getFailedTransactions() {
		    List<Transaction> transactions = new ArrayList<>();
		    String sql = "SELECT * FROM transaction " +"WHERE transaction_status = 'FAILED' " +"ORDER BY transaction_date DESC";
		    try (
		        Connection con = dataSource.getConnection();
		        PreparedStatement ps = con.prepareStatement(sql);
		        ResultSet rs = ps.executeQuery()
		    ) {
		        while (rs.next()) {
		            Transaction transaction = new Transaction();
		            transaction.setTransactionid(rs.getInt("transaction_id"));
		            transaction.setAccountnumber(rs.getLong("account_number"));
		            transaction.setTransactionType(rs.getString("transaction_type"));
		            transaction.setAmount(rs.getDouble("amount"));
		            transaction.setPaymentmethod(rs.getString("payment_method"));
		            transaction.setTransactionstatus(rs.getString("transaction_status"));
		            transaction.setFailurereason(rs.getString("failure_reason"));
                    transactions.add(transaction);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return transactions;
		}
}