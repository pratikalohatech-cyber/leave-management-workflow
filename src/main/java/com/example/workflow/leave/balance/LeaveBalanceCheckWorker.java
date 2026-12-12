package com.example.workflow.leave.balance;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
  public class LeaveBalanceCheckWorker {

    private static final Logger LOG = LoggerFactory.getLogger(LeaveBalanceCheckWorker.class);

    private static final int LEAVE_BALANCE = 10;

    @JobWorker(type = "check-leave-balance")
    public Map<String, Object> checkBalance(final ActivatedJob job) {

      int requestedDays = Integer.parseInt(
        job.getVariable("numberOfLeaves").toString()
      );

      LOG.info("Checking leave balance");
      LOG.info("Requested leaves: {}", requestedDays);
      LOG.info("Available leave balance: {}", LEAVE_BALANCE);

      // TODO: Fetch employee leave balance from database

      // Return available leave balance to the process
      return Map.of("leaveBalance", LEAVE_BALANCE);
    }
  }
