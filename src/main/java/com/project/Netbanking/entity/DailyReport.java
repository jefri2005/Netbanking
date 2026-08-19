package com.project.Netbanking.entity;

import java.time.LocalDate;

public class DailyReport {
	private int reportid;
	private LocalDate transactiondate;
	private int totaltransaction;
	private double totaldeposit;
	private double totalwithdrawals;
	private double totaltransfer;
public int getReportid() {
	return reportid;
}
public void setReportid(int reportid) {
	this.reportid=reportid;
}
public LocalDate getTransactiondate() {
	return transactiondate;
}
public void setTransactiondate(LocalDate transactiondate) {
	this.transactiondate=transactiondate;
}
public int getTotaltransaction() {
	return totaltransaction;
}
public void setTotaltransaction(int totaltransaction) {
	this.totaltransaction=totaltransaction;
}
public double getTotaldeposit() {
	return totaldeposit;
}
public void setTotaldeposit(double totaldeposit) {
	this.totaldeposit=totaldeposit;
}
public double getTotalwithdrawals() {
	return totalwithdrawals;
}
public void setTotalwithdrawals(double totalwithdrawals) {
	this.totalwithdrawals=totalwithdrawals;
}
public double getTotaltransfer() {
	return totaltransfer;
}
public void setTotaltransfer(double totaltransfer) {
	this.totaltransfer=totaltransfer;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
