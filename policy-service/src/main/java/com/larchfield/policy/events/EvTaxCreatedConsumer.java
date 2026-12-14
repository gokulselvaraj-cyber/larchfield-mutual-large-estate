package com.larchfield.policy.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.model.*;

@Component
public class EvTaxCreatedConsumer {
    private final AuditTrail auditTrail;

    public EvTaxCreatedConsumer(AuditTrail auditTrail) {
        this.auditTrail = auditTrail;
    }

    @KafkaListener(topics = "ev.tax.created", groupId = "policy-service")
    public void onMessage(String id) {
        auditTrail.recordConsumed(p);
    }
}
