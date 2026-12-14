package com.larchfield.policy.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.model.*;

@Component
public class EvChargebackCreatedConsumer {
    private final AuditTrail auditTrail;

    public EvChargebackCreatedConsumer(AuditTrail auditTrail) {
        this.auditTrail = auditTrail;
    }

    @KafkaListener(topics = "ev.chargeback.created", groupId = "policy-service")
    public void onMessage(String id) {
        auditTrail.recordConsumed(p);
    }
}
