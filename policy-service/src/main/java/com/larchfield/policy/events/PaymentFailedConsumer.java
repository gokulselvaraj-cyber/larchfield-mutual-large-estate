package com.larchfield.policy.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.model.*;

@Component
public class PaymentFailedConsumer {
    private final PolicyService policyService;

    public PaymentFailedConsumer(PolicyService policyService) {
        this.policyService = policyService;
    }

    @KafkaListener(topics = "payment.failed", groupId = "policy-service")
    public void onMessage(String id) {
        policyService.flagLapse(p);
    }
}
