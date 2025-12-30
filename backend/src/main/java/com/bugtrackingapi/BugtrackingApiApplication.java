package com.bugtrackingapi;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


 
@SpringBootApplication
public class BugtrackingApiApplication {
	
	//define a logger object for this class
	private static final Logger LOGGER = LoggerFactory.getLogger(BugtrackingApiApplication.class);

	public static void main(String[] args) {
		LOGGER.debug("Bug Tracking Started at 8090 - Shubham");
		SpringApplication.run(BugtrackingApiApplication.class, args);
		LOGGER.info("HURRAYYYY!!!!");
	}

}