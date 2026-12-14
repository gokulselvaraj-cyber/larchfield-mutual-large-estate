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
public class EndorsementController {
    private final PolicyValidator policyValidator;
    private final EndorsementService endorsementService;
    private final KafkaTemplate kafka;

    public EndorsementController(PolicyValidator policyValidator, EndorsementService endorsementService, KafkaTemplate kafka) {
        this.policyValidator = policyValidator;
        this.endorsementService = endorsementService;
        this.kafka = kafka;
    }

    @PostMapping("/endorsements")
    public void create(@RequestBody EndorsementRequest req) {
        policyValidator.validateEndorsement(req);
        endorsementService.apply(req);
        kafka.send("policy.endorsed", id);
    }
}
