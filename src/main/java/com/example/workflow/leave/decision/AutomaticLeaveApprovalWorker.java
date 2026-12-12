package com.example.workflow.leave.decision;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;

@Component
    public class AutomaticLeaveApprovalWorker {

        private static final Logger LOG =
            LoggerFactory.getLogger(AutomaticLeaveApprovalWorker.class);

        @JobWorker(type = "auto-approved")
            public Map<String, Object> approveAutomatically() {

            LOG.info("Automatically approving leave request");

            // TODO: Update leave application status to APPROVED in DB
            // TODO: Deduct approved leaves from available leave balance

            return Map.of(
                "leaveStatus", "APPROVED",
                "comment", "Leave automatically approved!"
            );
        }
    }
