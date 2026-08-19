package com.project.Netbanking.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.Netbanking.entity.DailyReport;

@Repository
public class DailyreportRepository {

    @Autowired
    private DataSource dataSource;
    public boolean saveReport(DailyReport report) {
        String sql = "INSERT INTO daily_report " +"(transaction_date, total_transaction, total_deposit, " + "total_withdrawals, total_transfer) " +"VALUES (?, ?, ?, ?, ?)";
        try (Connection con = dataSource.getConnection();
   	         PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, java.sql.Date.valueOf(report.getTransactiondate()));
            ps.setInt(2, report.getTotaltransaction());
            ps.setDouble(3, report.getTotaldeposit());
            ps.setDouble(4, report.getTotalwithdrawals());
            ps.setDouble(5, report.getTotaltransfer());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public List<DailyReport> getAllReports() {
        List<DailyReport> reports = new ArrayList<>();
        String sql = "SELECT * FROM daily_report ORDER BY transaction_date DESC";
        try (Connection con = dataSource.getConnection();
   	         PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DailyReport report = new DailyReport();               
                report.setTransactiondate(rs.getDate("transaction_date").toLocalDate());
                report.setTotaltransaction(rs.getInt("total_transaction"));
                report.setTotaldeposit(rs.getDouble("total_deposit"));
                report.setTotalwithdrawals(rs.getDouble("total_withdrawals"));
                report.setTotaltransfer(rs.getDouble("total_transfer"));
                reports.add(report);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return reports;
    }
}