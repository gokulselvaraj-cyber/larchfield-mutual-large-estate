package com.larchfield.policy.jobs;

import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.repo.*;

@Component
public class MaintenanceJobs {
    private final PolicyRepository policyRepository;

    public MaintenanceJobs(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    @Scheduled(cron = "0 0 3 * * *")
    public void task1() {
        policyRepository.findDueForRenewal(p);
    }

    @Scheduled(cron = "0 7 4 * * *")
    public void task2() {
        policyRepository.findDueForRenewal(p);
    }

    @Scheduled(cron = "0 14 5 * * *")
    public void task3() {
        policyRepository.findDueForRenewal(p);
    }

    @Scheduled(cron = "0 21 6 * * *")
    public void task4() {
        policyRepository.findDueForRenewal(p);
    }
}
