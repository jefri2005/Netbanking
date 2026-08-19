package com.project.Netbanking.entity;

import java.time.LocalDateTime;

public class Transaction {
    private int transactionid;
    private long accountnumber;
    private String transactiontype;
    private double amount;
    private LocalDateTime transactiondate;
    private String paymentmethod;
    private String  branchcode;
    private String transactionstatus;
    private String failurereason;

    public Transaction() {
    }
    public Transaction(int transactionid, long accountnumber, String transactiontype,Double amount,LocalDateTime transactiondate,String paymentmethod, String branchcode,String transactionstatus, String failurereason) {
        this.transactionid = transactionid;
        this.accountnumber = accountnumber;
        this.transactiontype=transactiontype;
        this.amount = amount;
        this.transactiondate = transactiondate;
        this.paymentmethod=paymentmethod;  
        this.branchcode=branchcode;
        this.transactionstatus=transactionstatus;
        this.failurereason=failurereason;
    }
    public int getTransactionid() {
        return transactionid;
    }
    public void setTransactionid(int transactionid) {
        this.transactionid= transactionid;
    }
    public long getAccountnumber() {
    	return accountnumber;
    }
    public void setAccountnumber(long accountnumber) {
    	this.accountnumber=accountnumber;
    }  	
    public String getTransactionType() {
        return transactiontype;
    }
    public void setTransactionType(String transactiontype) {
        this.transactiontype = transactiontype;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public LocalDateTime getTransactiondate() {
        return transactiondate;
    }
    public void setTransactiondate(LocalDateTime transactiondate) {
        this.transactiondate = transactiondate;
    }
    public String getPaymentmethod() {
    	return paymentmethod;
    }
    public void setPaymentmethod(String paymentmethod) {
    	this.paymentmethod=paymentmethod;
    }
    public String getBranchcode() {
    	return branchcode;
    }
    public void setBranchcode(String branchcode) {
    	this.branchcode=branchcode;
    }
    public String getTransactionstatus() {
    	return transactionstatus;
    }
    public void setTransactionstatus(String transactionstatus) {
    	this.transactionstatus=transactionstatus;
    }
    public String getFailurereason() {
    	return failurereason;
    }
    public void setFailurereason(String failurereason) {
    	this.failurereason=failurereason;
    }
	public static void main(String[] args) {
	

	}

}
