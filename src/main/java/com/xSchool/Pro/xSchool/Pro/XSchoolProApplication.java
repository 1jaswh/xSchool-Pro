package com.xSchool.Pro.xSchool.Pro;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class XSchoolProApplication {

	private static final Logger logger = LoggerFactory.getLogger(XSchoolProApplication.class);

	public static void main(String[] args) {
		logger.info("Starting xSchool-Pro application...");
		SpringApplication.run(XSchoolProApplication.class, args);
		logger.info("xSchool-Pro application started successfully.");
	}

}
