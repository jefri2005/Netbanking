package com.project.Netbanking.service;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.Netbanking.entity.Account;
import com.project.Netbanking.entity.Transaction;
import com.project.Netbanking.repository.AccountRepository;
import com.project.Netbanking.repository.TransactionRepository;
@Service
public class AccountService {
    @Autowired
    private AccountRepository repository;
    public Account getAccount(int accountNumber) {
        return repository.account(accountNumber);
    }
    public double getBalance(int accountNumber) {
        return repository.Balance(accountNumber);
    }
    @Autowired
    private TransactionRepository transactionRepository;

    public boolean deposit(int accountNumber, double amount, String paymentmethod) {
        boolean deposited = repository.deposit(accountNumber, amount);
        if (!deposited) {
            return false;
        }
        Transaction transaction = new Transaction();
        transaction.setAccountnumber(accountNumber);
        transaction.setTransactionType("DEPOSIT");
        transaction.setAmount(amount);
        transaction.setTransactiondate(java.time.LocalDateTime.now());
        transaction.setPaymentmethod(paymentmethod);
        transaction.setTransactionstatus("SUCCESS");
        transaction.setFailurereason(null);
        transactionRepository.getSavetransaction(transaction);
        return true;
    }
    public boolean withdraw(int accountNumber, double amount, String paymentmethod) {
        double balance = repository.Balance(accountNumber);
        if (balance < amount) {
            return false;
        }
        if(amount > 50000) {
        	System.out.println("Withdrwal limit excceded");
        	return false;
        }
        boolean withdrawn = repository.withdraw(accountNumber, amount);
        if (!withdrawn) {
            return false;
        }
        Transaction transaction = new Transaction();
        transaction.setAccountnumber(accountNumber);
        transaction.setTransactionType("WITHDRAW");
        transaction.setAmount(amount);
        transaction.setTransactiondate(java.time.LocalDateTime.now());
        transaction.setPaymentmethod(paymentmethod);
        transaction.setTransactionstatus("SUCCESS");
        transaction.setFailurereason(null);
        transactionRepository.getSavetransaction(transaction);
        return true;
    }
    public boolean createAccount(Account account) {
        if (account.getAccountnumber() !=account.getReconfirmaccountnumber()) {
            return false;
        }
        if (account.getIfsccode() == null || !account.getIfsccode().matches("^[A-Z]{4}0[A-Z0-9]{6}$")) {
            return false;
        }
        if (account.getBankname() == null || account.getBankname().trim().isEmpty()) {
            return false;
        }
        if (account.getBranch() == null ||account.getBranch().trim().isEmpty()) {
            return false;
        }
        if(account.getBranchcode()==null || account.getBranchcode().trim().isEmpty()) {
        	return false;
        }
        return repository.createAccount(account);
    }
    public boolean transfer(int fromAccount, int toAccount, double amount) {
        boolean transferred = repository.transfer(fromAccount, toAccount, amount);
        if (transferred) {
            Transaction t1 = new Transaction();
            t1.setAccountnumber(fromAccount);
            t1.setTransactionType("TRANSFER_OUT");
            t1.setAmount(amount);
            t1.setTransactiondate(LocalDateTime.now());
            transactionRepository.getSavetransaction(t1);

            Transaction t2 = new Transaction();
            t2.setAccountnumber(toAccount);
            t2.setTransactionType("TRANSFER_IN");
            t2.setAmount(amount);
            t2.setTransactiondate(LocalDateTime.now());
            transactionRepository.getSavetransaction(t2);
        }
        return transferred;
    }
    public String Updateaccount(Account account) {
    	boolean Updated=repository.Updateaccount(account);
    	if(Updated) {
    		return "Account Updated Successfully";  		
    	}
    	return "Updation Failed";
    }
}