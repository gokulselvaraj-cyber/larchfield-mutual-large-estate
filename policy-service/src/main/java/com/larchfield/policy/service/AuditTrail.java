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
public class AuditTrail {
    private final AuditRepository auditRepository;

    public AuditTrail(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public void recordUpdate(String policyNo, String action) {
        auditRepository.insertUpdate(p);
    }

    public void recordCancel(String policyNo, String action) {
        auditRepository.insertCancel(p);
    }

    public void recordEndorsement(String policyNo, String action) {
        auditRepository.insertEndorsement(p);
    }

    public void recordConsumed(String policyNo, String action) {
        auditRepository.insertConsumed(p);
    }
}
