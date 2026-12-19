package com.setu.backend.scheduled;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Build Guide Step 13 — reference pattern for every automated/background
 * job in this project (also reused in Step 16 for notifications, and
 * Step 8's low-stock checks if you choose to automate those too).
 *
 * fixedRate is in milliseconds — 86400000 = once every 24 hours.
 * For local testing, temporarily shorten this so you don't wait a day
 * to see it fire.
 */
@Component
public class ComplianceAlertScheduler {

    @Scheduled(fixedRate = 86400000)
    public void checkExpiringCompliance() {
        // TODO (Step 13):
        //  1. Query all employees' compliance.insuranceExpiry / certExpiry
        //  2. For anything expiring within 30 days, insert a Notification document
        //  3. HR/CEO dashboards then just read from the notifications collection —
        //     they don't need to know this job exists.
        System.out.println("[Scheduled] Checking for expiring insurance/certifications...");
    }
}
