package com.larchfield.policy.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.model.*;

@Component
public class PaymentReceivedConsumer {
    private final PolicyService policyService;

    public PaymentReceivedConsumer(PolicyService policyService) {
        this.policyService = policyService;
    }

    @KafkaListener(topics = "payment.received", groupId = "policy-service")
    public void onMessage(String id) {
        policyService.markPaid(p);
    }
}
