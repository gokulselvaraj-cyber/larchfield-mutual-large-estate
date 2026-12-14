package com.larchfield.policy.jobs;

import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.repo.*;

@Component
public class RenewalReminderJob {
    private final PolicyRepository policyRepository;
    private final NotificationService notificationService;

    public RenewalReminderJob(PolicyRepository policyRepository, NotificationService notificationService) {
        this.policyRepository = policyRepository;
        this.notificationService = notificationService;
    }

    @Scheduled(cron = "0 0 6 * * *")
    public void run() {
        policyRepository.findDueForRenewal(p);
        notificationService.send(p);
    }
}
