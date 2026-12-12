package com.example.workflow.leave.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;

@Component
    public class LeaveNotificationWorker {

        private static final Logger LOG =
            LoggerFactory.getLogger(LeaveNotificationWorker.class);

        @JobWorker(type = "send-email")
        public void sendLeaveStatusNotification(final ActivatedJob job) {

            LOG.info("Processing leave status notification");

            // TODO: Send email notification to employee
        }
    }
