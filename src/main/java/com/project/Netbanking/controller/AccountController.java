package com.project.Netbanking.controller;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.project.Netbanking.entity.Account;
import com.project.Netbanking.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {
    @Autowired
    private AccountService service;
    @GetMapping("/{accountNumber}")
    public Account getAccount(@PathVariable int accountNumber){
        return service.getAccount(accountNumber);
    }
    @GetMapping("/balance/{accountNumber}")
    public double getBalance(@PathVariable int accountNumber) {
        return service.getBalance(accountNumber);
    }
    @PostMapping("/deposit")
    public String deposit( @RequestParam int accountNumber, @RequestParam double amount,@RequestParam String paymentmethod) {
        boolean result = service.deposit(
                accountNumber,
                amount,
                paymentmethod);
        return result ? "Deposit successful" : "Deposit failed";
    }
    @PostMapping("/withdraw")
    public String withdraw(@RequestParam int accountNumber, @RequestParam double amount,@RequestParam String paymentmethod) {
        boolean result = service.withdraw(
                accountNumber,
                amount,
                paymentmethod);
        return result ? "Withdrawal successful" : "Withdrawal failed";
    }        @PostMapping("/create")
        public String createAccount(@RequestBody Account account) {
            if (service.createAccount(account)) {
                return "Account Created Successfully";
            }
            return "Account Creation Failed";
        }
        @PostMapping("/transfer")
        public String transfer(@RequestParam int fromAccount, @RequestParam int toAccount,@RequestParam double amount,@RequestParam String ifsccode,@RequestParam String branchcode) {
            if(service.transfer(fromAccount, toAccount, amount)) {
                return "Fund Transfer Successful";
            }
            return "Fund Transfer Failed";
        }
        @PutMapping("/update")
        public String Updatedaccount(@RequestBody Account account) {
        	return service.Updateaccount(account);
        }
    }
