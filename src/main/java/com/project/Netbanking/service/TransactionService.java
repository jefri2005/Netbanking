package com.project.Netbanking.service;
import java.util.List;
import com.project.Netbanking.repository.AccountRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Netbanking.entity.Account;
import com.project.Netbanking.entity.DailyReport;
import com.project.Netbanking.entity.Transaction;
import com.project.Netbanking.repository.TransactionRepository;
@Service
public class TransactionService {
	@Autowired
	  private TransactionRepository repository;
	@Autowired
	private AccountRepository accountRepository;
	public boolean getSavetransaction( Transaction transaction) {
		return repository.getSavetransaction(transaction); 
	}
	public List<Transaction> getTransactions(long accountNumber) {
	    return repository.getTransactions(accountNumber);
	}
	    public String transferMoney(
	        long fromAccountNumber,
	        long fromReconfirmAccountNumber,
            long toAccountNumber,
            long toReconfirmAccountNumber,
	        String ifscCode,
	        String branch,
	        double amount,
	        String paymentmethod,
	        String branchcode
	            ) {

	        if (fromAccountNumber != fromReconfirmAccountNumber) {
	            return "Sender account numbers do not match";
	        }
	        if (toAccountNumber != toReconfirmAccountNumber) {
	            return "Receiver account numbers do not match";
	        }
        if(!paymentmethod.equalsIgnoreCase("UPI")){
        	if(amount < 1) {
        		return "Invalid amount!";
        	}
        	if(amount >100000) {
        		return"Above Transfer limit";
        		}
         if(!paymentmethod.equalsIgnoreCase("Debit card")) {
        	 if(amount > 100000) {
        		 return "Above Debit card tansfer limit!";
        	 }
        	 if(!paymentmethod.equalsIgnoreCase("Cash")) {
        		 if(amount > 200000) {
        			 return "Above Maximum tansfer!";
        		 }
        		  if(!paymentmethod.equalsIgnoreCase("Bank transfer")) {
        			  if(amount < 50000) {
        				  return " Minimum transfer is 50000";
        			  }
        				  if(amount > 200000) {
        					  return "Maximum transfer is 200000";
        				  }
        		  } else {
        			    return "Invalid mode of transfer. Use CASH, BANK_TRANSFER, UPI or DEBIT_CARD";
        			}
        			  }
        		  }
        	return "Invalid payment method";
        }
	        Account receiver = accountRepository.findReceiverAccount(toAccountNumber,ifscCode,branch,branchcode);
	        if (receiver == null) {
	            return "Invalid receiver account, IFSC code, branch, branch code";
	        }
	        double senderBalance =accountRepository.Balance(fromAccountNumber);
	        if (senderBalance < amount) {
	            return "Insufficient balance";
	        }
	        boolean withdrawn =accountRepository.withdraw(fromAccountNumber,amount);
	        if (!withdrawn) {
	            return "Transfer failed while debiting sender";
	        }
	        boolean deposited =accountRepository.deposit(toAccountNumber,amount);
	        if (!deposited) {
	            return "Transfer failed while crediting receiver";
	        }
	        Transaction transaction = new Transaction();

	        transaction.setAccountnumber(fromAccountNumber);
	        transaction.setTransactionType("TRANSFER");
	        transaction.setAmount(amount);
	        transaction.setTransactiondate(java.time.LocalDateTime.now());
	        transaction.setPaymentmethod(paymentmethod);
	        transaction.setTransactionstatus("SUCCESS");
	        transaction.setFailurereason(null);
	        repository.getSavetransaction(transaction);
	        return "Transfer successful";
	    }
	    public DailyReport getDailyReport() {
	        return repository.getDailyReport(); 
	    }
	}