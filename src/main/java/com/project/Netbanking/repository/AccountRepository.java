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

@Repository
public class AccountRepository {
	@Autowired
	private DataSource dataSource;
	public Account account(long accountnumber) {
		String sql="SELECT * FROM account WHERE account_number=?";
		 try (Connection con = dataSource.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {
	ps.setLong(1, accountnumber);
	ResultSet rs=ps.executeQuery();
	if(rs.next()) {
		Account account=new  Account();
		account.setAccountnumber(rs.getLong("account_number"));
		account.SetCustomerid(rs.getInt("customer_id"));
		account.setAccounttype(rs.getString("account_type"));
		account.setBalance(rs.getDouble("balance"));
		account.setAccountstatus(rs.getString("account_status"));
		account.setBankname(rs.getString("bank_name"));
		account.setReconfirmaccountnumber(rs.getInt("reconfirm_accountnumber"));
		account.setBranch(rs.getString("branch"));
		account.setIfsccode(rs.getString("ifsc_code"));
		account.setBranchcode(rs.getString("branch_code"));
		return account;
		}
		  }catch(Exception e){
              e.printStackTrace();
          }
          return null;	
	}
	public double Balance(long accountNumber) {
	    String sql = "SELECT balance FROM account WHERE account_number = ?";
	    try (Connection con = dataSource.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setLong(1, accountNumber);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getDouble("balance");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return 0;
	}
	
	public boolean deposit(long accountNumber, double amount) {
	    String sql = "UPDATE account SET balance = balance + ? WHERE account_number = ?";
	    try (Connection con = dataSource.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setDouble(1, amount);
	        ps.setLong(2, accountNumber);
	        int rows = ps.executeUpdate();
	        return rows > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	public boolean withdraw(long accountNumber, double amount ) {
	    String sql = "UPDATE account SET balance = balance - ? WHERE account_number = ? AND balance >= ?";
	    try (Connection con = dataSource.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setDouble(1, amount);
	        ps.setLong(2, accountNumber);
	        ps.setDouble(3, amount);
	        int rows = ps.executeUpdate();
	        return rows > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	public boolean createAccount(Account account) {
	    String sql = "INSERT INTO account(account_number, customer_id, account_type, balance, account_status,bank_name,reconfirm_accountnumber,branch,ifsc_code,branch_code) VALUES(?,?,?,?,?,?,?,?,?,?)";
	    try (Connection con = dataSource.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setLong(1, account.getAccountnumber());
	        ps.setInt(2, account.getCustomerid());
	        ps.setString(3, account.getAccounttype());
	        ps.setDouble(4, account.getBalance());
	        ps.setString(5, account.getAccountstatus());
	        ps.setString(6, account.getBankname());
	        ps.setLong(7,account.getReconfirmaccountnumber());
	        ps.setString(8,account.getBranch());
	        ps.setString(9,account.getIfsccode());
	        ps.setString(10, account.getBranchcode());
	        int rows = ps.executeUpdate();
	        return rows > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	public boolean transfer(long fromAccount, long toAccount, double amount) {
	    Connection con = null;
	    try {
	        con = dataSource.getConnection();
	        con.setAutoCommit(false);
	        String withdrawSql = "UPDATE account SET balance = balance - ? WHERE account_number = ? AND balance >= ?";
	        PreparedStatement ps1 = con.prepareStatement(withdrawSql);
	        ps1.setDouble(1, amount);
	        ps1.setLong(2, fromAccount);
	        int rows1 = ps1.executeUpdate();
	        if (rows1 == 0) {
	            con.rollback();
	            return false;
	        }
	        String depositSql = "UPDATE account SET balance = balance + ? WHERE account_number = ?";
	        PreparedStatement ps2 = con.prepareStatement(depositSql);
	        ps2.setDouble(1, amount);
	        ps2.setLong(2, toAccount);
	        int rows2 = ps2.executeUpdate();
	        if (rows2 == 0) {
	            con.rollback();
	            return false;
	        }
	        con.commit();
	        return true;
	    } catch (Exception e) {
	        e.printStackTrace();
	        try {
	            if (con != null)
	                con.rollback();
	        } catch (Exception ex) {
	        }
	    }
	    return false;
	}
	public List<Account> getAllAccounts() {
	    List<Account> accounts = new ArrayList<>();
	    String sql = "SELECT * FROM account";
	    try (Connection con = dataSource.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Account account = new Account();
	            account.setAccountnumber(rs.getLong("account_number"));
	            account.SetCustomerid(rs.getInt("customer_id"));
	            account.setAccounttype(rs.getString("account_type"));
	            account.setBalance(rs.getDouble("balance"));
                account.setAccountstatus(rs.getString("account_status"));
                account.setBankname(rs.getString("bank_name"));
	            account.setBranch(   rs.getString("branch"));
	            account.setIfsccode( rs.getString("ifsc_code"));
	            account.setReconfirmaccountnumber(rs.getLong("reconfirm_accountnumber"));
	            account.setBranchcode(rs.getString("branch_code"));
	            accounts.add(account);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return accounts;
	}
	public Account findReceiverAccount(long accountNumber, String ifscCode, String branch,String branchcode) {
	    String sql = "SELECT * FROM account " +"WHERE account_number = ? " + " AND ifsc_code = ? " + " AND branch = ?" + "AND branch_code =?";
	    try (Connection con = dataSource.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setLong(1, accountNumber);
	        ps.setString(2, ifscCode);
	        ps.setString(3, branch);
	        ps.setString(4, branchcode);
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
                account.setBranchcode(rs.getString("branch_code"));;
	            return account;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	public boolean Updateaccount(Account account) {
		String sql=" UPDATE account SET " + " bank_name=?, " + " branch=?, " + "branch_code=?, " +
" ifsc_code= ?,"+"account_status=?,"+ " account_type=?," +"customer_id=? "+" WHERE account_number=?"	;
		 try (Connection con = dataSource.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setString(1,account.getBankname());
		        ps.setString(2, account. getBranch());
		        ps.setString(3, account.getBranchcode());
		        ps.setString(4, account.getIfsccode());
		        ps.setString(5, account.getAccountstatus());
		        ps.setString(6, account.getAccounttype());
		        ps.setInt(7, account.getCustomerid());
		        ps.setLong(8, account.getAccountnumber());
		        int rows = ps.executeUpdate();
		        System.out.println("Rows updated: " + rows);
		        return rows > 0;

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return false;
		}
	
 static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
