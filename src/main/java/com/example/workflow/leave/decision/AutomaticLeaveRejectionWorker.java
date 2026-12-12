package com.example.workflow.leave.decision;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;

@Component
    public class AutomaticLeaveRejectionWorker {

        private static final Logger LOG =
            LoggerFactory.getLogger(AutomaticLeaveRejectionWorker.class);

        @JobWorker(type = "auto-rejected")
            public Map<String, Object> rejectAutomatically(final ActivatedJob job) {

            LOG.info("Automatically rejecting leave request due to insufficient balance");

            // TODO: Update leave application status to REJECTED in DB

            return Map.of(
                "leaveStatus", "REJECTED",
                "comment", "Insufficient leave balance!"
            );
        }
    }
