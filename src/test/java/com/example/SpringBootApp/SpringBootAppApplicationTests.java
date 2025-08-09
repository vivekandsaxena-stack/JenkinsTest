package com.example.SpringBootApp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootTest
class SpringBootAppApplicationTests {

	public	static final Logger logger = LoggerFactory.getLogger(SpringBootAppApplicationTests.class);

	@Test
	void contextLoads() {
		logger.info("Testing if the application context loads successfully.");
		assertEquals(true, true, "Context should load successfully");
	}

}
