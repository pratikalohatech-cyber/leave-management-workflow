package com.example.workflow.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication(scanBasePackages = "com.example.workflow")
public class LeaveApplication {

  private static final Logger LOG = LoggerFactory.getLogger(LeaveApplication.class);

  public static void main(String[] args) {
    LOG.info("Starting leave application");
    SpringApplication.run(LeaveApplication.class, args);
  }
}

