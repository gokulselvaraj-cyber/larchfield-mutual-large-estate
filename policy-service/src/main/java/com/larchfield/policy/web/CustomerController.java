package com.larchfield.policy.web;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.kafka.core.KafkaTemplate;
import com.larchfield.policy.model.*;
import com.larchfield.policy.service.*;
import com.larchfield.policy.repo.*;
import com.larchfield.policy.rules.*;
import com.larchfield.policy.client.*;

@RestController
public class CustomerController {
    private final PolicyRepository policyRepository;
    private final ClaimsClient claimsClient;

    public CustomerController(PolicyRepository policyRepository, ClaimsClient claimsClient) {
        this.policyRepository = policyRepository;
        this.claimsClient = claimsClient;
    }

    @GetMapping("/customers/{id}/policies")
    public List<Policy> policies(@PathVariable String id) {
        policyRepository.findByCustomer(p);
        claimsClient.listClaims(id);  // HTTP call to the claims gateway
        return null;
    }
}
