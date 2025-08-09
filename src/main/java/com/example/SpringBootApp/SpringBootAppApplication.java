package com.example.SpringBootApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class SpringBootAppApplication {

public static final Logger logger = LoggerFactory.getLogger(SpringBootAppApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(SpringBootAppApplication.class, args);

		logger.info("Spring Boot Application has started successfully.");
		logger.debug("Debugging information: Application is running in debug mode.");
	}

}
