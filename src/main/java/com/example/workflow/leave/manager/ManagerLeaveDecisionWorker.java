package com.example.workflow.leave.manager;

import java.util.Map;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;

@Component
    public class ManagerLeaveDecisionWorker {

        private static final Logger LOG =
            LoggerFactory.getLogger(ManagerLeaveDecisionWorker.class);

        @JobWorker(type = "manager-accepts")
        public Map<String, Object> approveLeave(final ActivatedJob job) {

            String comment = getComment(job);

            LOG.info("Leave approved by manager");

            // TODO: Update leave application status to APPROVED in DB
            // TODO: Deduct leaves from available leave balance

            return Map.of(
                "leaveStatus", "APPROVED",
                "comment", comment
            );
        }

        @JobWorker(type = "manager-rejected")
        public Map<String, Object> rejectLeave(final ActivatedJob job) {

            String comment = getComment(job);

            LOG.info("Leave rejected by manager");

            // TODO: Update leave application status to REJECTED in DB

            return Map.of(
                "leaveStatus", "REJECTED",
                "comment", comment
            );
        }

        private String getComment(final ActivatedJob job) {

            String comment = Objects.toString(
                job.getVariable("comment"), ""
            );

            return comment.isBlank() ? "No comments!" : comment;
        }
    }
