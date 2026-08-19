package com.project.Netbanking.entity;
public class TransferRequest {
	    private long fromAccountNumber;
	    private long fromReconfirmAccountNumber;
	    private long toAccountNumber;
	    private long toReconfirmAccountNumber;
	    private String ifscCode;
	    private String branch;
	    private double amount;
	    private String paymentmethod;
	    public String branchcode;
	    
	    public long getFromAccountNumber() {
	        return fromAccountNumber;
	    }
	    public void setFromAccountNumber(long fromAccountNumber) {
	        this.fromAccountNumber = fromAccountNumber;
	    }
	    public long getFromReconfirmAccountNumber() {
	        return fromReconfirmAccountNumber;
	    }
	    public void setFromReconfirmAccountNumber(long fromReconfirmAccountNumber) {
	        this.fromReconfirmAccountNumber = fromReconfirmAccountNumber;
	    }
	    public long getToAccountNumber() {
	        return toAccountNumber;
	    }
	    public void setToAccountNumber(long toAccountNumber) {
	        this.toAccountNumber = toAccountNumber;
	    }
	    public long getToReconfirmAccountNumber() {
	        return toReconfirmAccountNumber;
	    }
	    public void setToReconfirmAccountNumber(long toReconfirmAccountNumber) {
	        this.toReconfirmAccountNumber = toReconfirmAccountNumber;
	    }
	    public String getIfscCode() {
	        return ifscCode;
	    }
	    public void setIfscCode(String ifscCode) {
	        this.ifscCode = ifscCode;
	    }
	    public String getBranch() {
	        return branch;
	    }
	    public void setBranch(String branch) {
	        this.branch = branch;
	    }
	    public double getAmount() {
	        return amount;
	    }
	    public void setAmount(double amount) {
	        this.amount = amount;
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
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}
}
