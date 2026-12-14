package com.larchfield.policy.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.model.*;

@Component
public class EvSettlementCreatedConsumer {
    private final AuditTrail auditTrail;

    public EvSettlementCreatedConsumer(AuditTrail auditTrail) {
        this.auditTrail = auditTrail;
    }

    @KafkaListener(topics = "ev.settlement.created", groupId = "policy-service")
    public void onMessage(String id) {
        auditTrail.recordConsumed(p);
    }
}
