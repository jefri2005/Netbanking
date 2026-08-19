package com.project.Netbanking.Schedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.project.Netbanking.entity.DailyReport;
import com.project.Netbanking.service.DailyreportService;
import com.project.Netbanking.service.TransactionService;
@Component
public class Bankschedule {
    @Autowired
    private TransactionService transactionService;
    @Autowired
    private DailyreportService dailyReportService;
    @Scheduled(fixedRate = 100000)
    public void runTask() {

        System.out.println(" BANK SCHEDULER RUNNING ");
        DailyReport report = transactionService.getDailyReport();
        boolean saved = dailyReportService.saveReport(report);
        if (saved) {
            System.out.println("Daily report saved successfully");
        } else {
            System.out.println("Daily report not saved");
        }
    }
}