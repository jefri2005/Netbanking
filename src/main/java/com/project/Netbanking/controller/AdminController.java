package com.project.Netbanking.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.project.Netbanking.entity.Account;
import com.project.Netbanking.entity.Admin;
import com.project.Netbanking.entity.DailyReport;
import com.project.Netbanking.entity.Transaction;
import com.project.Netbanking.entity.User;
import com.project.Netbanking.service.AdminService;
@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService service;
    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {
        return service.login(
            admin.getUsername(),
            admin.getPassword()
        );
    }
    @GetMapping("/customers")
    public List<User> getAllCustomers() {
        return service.getAllCustomers();
    }
    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return service.getAllAccounts();
    }
    @GetMapping("/customer/{customerId}")
    public User getCustomer(@PathVariable int customerId) {
        return service.getCustomer(customerId);
    }
    @GetMapping("/account/{accountnumber}")
    public Account getAccount(@PathVariable long accountnumber) {
    	return service.getAccount(accountnumber);
    }
    @GetMapping("/transaction")
    public List<Transaction> getAlltransaction(){
    	return service .getAlltransaction();
    }
    @GetMapping("/transactions/paymentmethod")
    public List<Transaction> getAlltransactionbypaymentmethod(@RequestParam String paymentmethod){
    	return service.getAlltransactionbypaymentmethod(paymentmethod);
    }
    @GetMapping("/daily_reports")
    public List<DailyReport> getDailyReports() {
        return service.getDailyReports();
    }
    @GetMapping("/transactions/type")
    public List<Transaction> getTransactionsByTransactionType(
            @RequestParam String transactionType) {
        return service.getTransactionsByTransactionType(transactionType);
    }
    @GetMapping("/transactions/failed")
    public List<Transaction> getFailedTransactions() {
        return service.getFailedTransactions();
    }
}