package com.project.Netbanking;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@SpringBootApplication
@EnableScheduling
public class NetbankingApplication {
	public static void main(String[] args) {
		SpringApplication.run(NetbankingApplication.class, args);
	}
}