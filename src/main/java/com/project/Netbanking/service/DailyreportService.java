package com.project.Netbanking.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.Netbanking.entity.DailyReport;
import com.project.Netbanking.repository.DailyreportRepository;
@Service
public class DailyreportService {
	@Autowired
	private DailyreportRepository repositoty;
	public boolean saveReport(DailyReport report) {
		return repositoty.saveReport(report);
	}
	public List<DailyReport> getAllreport(){
		return repositoty.getAllReports();		
	}
	public static void main(String[] args) {
	}
}
