	package com.project.Netbanking.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.Netbanking.entity.Transaction;
import com.project.Netbanking.entity.TransferRequest;
import com.project.Netbanking.service.TransactionService;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
	@Autowired
	private TransactionService service;
    @PostMapping("/save")
    public String getsaveTransaction(@RequestBody Transaction transaction) {
        boolean result = service.getSavetransaction(transaction);
        if (result) {
            return "Transaction saved successfully";
        } else {
            return "Failed to save transaction";
        }
	}
    @GetMapping("/history/{accountNumber}")
    public List<Transaction> getTransactions(@PathVariable long accountNumber) {
        return service.getTransactions(accountNumber);
    }
    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferRequest request) {
        return service.transferMoney(
                request.getFromAccountNumber(),
                request.getFromReconfirmAccountNumber(),
                request.getToAccountNumber(),
                request.getToReconfirmAccountNumber(),
                request.getIfscCode(),
                request.getBranch(),
                request.getAmount(),
                request.getPaymentmethod(),
                request.getBranchcode());
                
    }
}
