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
public class PolicyController {
    private final PolicyService policyService;
    private final PolicyValidator policyValidator;
    private final KafkaTemplate kafka;
    private final RateService rateService;
    private final DocumentService documentService;

    public PolicyController(PolicyService policyService, PolicyValidator policyValidator, KafkaTemplate kafka, RateService rateService, DocumentService documentService) {
        this.policyService = policyService;
        this.policyValidator = policyValidator;
        this.kafka = kafka;
        this.rateService = rateService;
        this.documentService = documentService;
    }

    @GetMapping("/policies/{id}")
    public Policy get(@PathVariable String id) {
        policyService.find(id);
        return null;
    }

    @PostMapping("/policies")
    public Policy issue(@RequestBody PolicyRequest req) {
        policyValidator.validateIssue(req);
        policyService.issue(req);
        kafka.send("policy.issued", id);
        return null;
    }

    @PutMapping("/policies/{id}")
    public Policy update(@PathVariable String id, @RequestBody PolicyRequest req) {
        policyValidator.validateUpdate(req);
        policyService.update(p);
        return null;
    }

    @PostMapping("/policies/{id}/renew")
    public Policy renew(@PathVariable String id) {
        rateService.reprice(p); documentService.issueRenewal(p);
        policyService.renew(id);
        return null;
    }

    @PostMapping("/policies/{id}/cancel")
    public Policy cancel(@PathVariable String id) {
        rateService.refundQuote(p);
        documentService.issueCancellation(p);
        policyService.cancel(id);
        kafka.send("policy.cancelled", id);
        return null;
    }
}
