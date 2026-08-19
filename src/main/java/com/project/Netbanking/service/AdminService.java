package com.project.Netbanking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Netbanking.entity.Account;
import com.project.Netbanking.entity.Admin;
import com.project.Netbanking.entity.DailyReport;
import com.project.Netbanking.entity.Transaction;
import com.project.Netbanking.entity.User;
import com.project.Netbanking.repository.AccountRepository;
import com.project.Netbanking.repository.AdminRepository;
import com.project.Netbanking.repository.DailyreportRepository;
import com.project.Netbanking.repository.TransactionRepository;
import com.project.Netbanking.repository.UserRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private DailyreportRepository dailyreportRepository;

    public String login(String username, String password) {
        Admin admin = repository.login(username, password);
        if (admin != null) {
            return "Admin Login Successful";
        }
        return "Invalid Admin Username or Password";
    }
    public List<User> getAllCustomers() {
        return userRepository.getAllCustomers();
    }
    public List<Account> getAllAccounts() {
        return accountRepository.getAllAccounts();
    }
    public User getCustomer(int customerId) {
        return repository.getCustomer(customerId);
    }
    public Account getAccount(long accountnumber) {
        return repository.getAccount(accountnumber);
    }
    public List<Transaction> getAlltransaction() {
        return transactionRepository.getAllTransactions();
    }
    public List<Transaction> getAlltransactionbypaymentmethod(String paymentmethod) {
        return transactionRepository.getAlltransactionbypaymentmethod(paymentmethod);
    }
    public List<DailyReport> getDailyReports() {
        return dailyreportRepository.getAllReports();
    }
    public List<Transaction> getTransactionsByTransactionType(
            String transactionType) {
        return transactionRepository.getTransactionsByTransactionType(transactionType);
    }
    public List<Transaction> getFailedTransactions() {
        return transactionRepository.getFailedTransactions();
    }
}