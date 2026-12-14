package com.larchfield.policy.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.model.*;

@Component
public class LegacyBrokerFeedConsumer {
    private final PolicyService policyService;

    public LegacyBrokerFeedConsumer(PolicyService policyService) {
        this.policyService = policyService;
    }

    @KafkaListener(topics = "broker.feed.v0", groupId = "policy-service")
    public void onMessage(String id) {
        policyService.find(id);
    }
}
