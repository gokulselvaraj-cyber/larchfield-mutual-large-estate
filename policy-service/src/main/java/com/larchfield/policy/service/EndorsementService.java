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
public class EndorsementService {
    private final PolicyRepository policyRepository;
    private final AuditTrail auditTrail;

    public EndorsementService(PolicyRepository policyRepository, AuditTrail auditTrail) {
        this.policyRepository = policyRepository;
        this.auditTrail = auditTrail;
    }

    public void apply(EndorsementRequest req) {
        policyRepository.updateEndorsement(p);
        auditTrail.recordEndorsement(p);
    }
}
