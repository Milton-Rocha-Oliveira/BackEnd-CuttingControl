package com.company.cutting_control;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CuttingControlApplication {

	public static void main(String[] args) {
		SpringApplication.run(CuttingControlApplication.class, args);
	}

}
