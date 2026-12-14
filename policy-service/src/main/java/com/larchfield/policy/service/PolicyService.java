package com.larchfield.policy.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import com.larchfield.policy.model.*;
import com.larchfield.policy.*;

@Service
public class PolicyService {
    private final PolicyRepository policyRepository;
    private final NumberAllocator numberAllocator;
    private final RateService rateService;
    private final CoverageRepository coverageRepository;
    private final AuditTrail auditTrail;
    private final NotificationService notificationService;

    public PolicyService(PolicyRepository policyRepository, NumberAllocator numberAllocator, RateService rateService, CoverageRepository coverageRepository, AuditTrail auditTrail, NotificationService notificationService) {
        this.policyRepository = policyRepository;
        this.numberAllocator = numberAllocator;
        this.rateService = rateService;
        this.coverageRepository = coverageRepository;
        this.auditTrail = auditTrail;
        this.notificationService = notificationService;
    }

    public Policy find(String id) {
        policyRepository.findById(id);
        return null;
    }

    public Policy issue(PolicyRequest req) {
        numberAllocator.next(p);
        rateService.priceIssue(req);
        policyRepository.insert(p);
        coverageRepository.insertAll(p);
        return null;
    }

    public Policy update(String id, PolicyRequest req) {
        policyRepository.updateDetails(p);
        auditTrail.recordUpdate(p);
        return null;
    }

    public Policy renew(String id) {
        policyRepository.updateRenewal(p);
        return null;
    }

    public Policy cancel(String id) {
        policyRepository.updateCancellation(p);
        auditTrail.recordCancel(p);
        return null;
    }

    public void markPaid(String policyNo) {
        policyRepository.updatePaid(p);
    }

    public void flagLapse(String policyNo) {
        policyRepository.updateLapse(p);
        notificationService.send(p);
    }
}
