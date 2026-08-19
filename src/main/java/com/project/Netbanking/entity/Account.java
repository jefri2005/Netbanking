package com.project.Netbanking.entity;


public class Account {

    private long accountnumber;
    private int customerid;
    private String accounttype;
    private double balance;
    private String accountstatus;
    private String bankname;
    private  long reconfirmaccountnumber;
    private String branch;
    private String ifsccode;
    private String branchcode;
    public Account() {
    	
    }
        public long getAccountnumber() {
            return accountnumber;
        }
        public void setAccountnumber(long accountnumber) {
            this.accountnumber = accountnumber;
        }
        public int getCustomerid() {
            return customerid;
        }
        public void SetCustomerid(int customerid) {
            this.customerid= customerid;
        }
        public String getAccounttype() {
            return accounttype;
        }
        public void setAccounttype(String accounttype) {
            this.accounttype = accounttype;
        }
        public double getBalance() {
            return balance;
        }
        public void setBalance(double balance) {
            this.balance = balance;
        }
        public String getAccountstatus() {
            return accountstatus;
        }
        public void setAccountstatus(String accountstatus) {
            this.accountstatus = accountstatus;
        }
        public String getBankname() {
        	return bankname;
        }
        public void setBankname(String bankname) {
        	this.bankname=bankname;
        }
        public long getReconfirmaccountnumber() {
        	return reconfirmaccountnumber;
        }
        public void setReconfirmaccountnumber(long reconfirmaccountnumber) {
        	this.reconfirmaccountnumber=reconfirmaccountnumber;
        }
        public String getBranch() {
        	return branch;
        }
        public void setBranch(String branch) {
        	this.branch=branch;
        }
        public String getIfsccode() {
        	return ifsccode;
        }
        public void setIfsccode(String ifsccode) {
        	this.ifsccode=ifsccode;			
        }
        public String getBranchcode() {
        	return branchcode;
        }
        public void setBranchcode(String branchcode) {
        	this.branchcode=branchcode;
        }
        
        
    }

