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
public class BeneficiaryController {
    private final BeneficiaryService beneficiaryService;
    private final KafkaTemplate kafka;

    public BeneficiaryController(BeneficiaryService beneficiaryService, KafkaTemplate kafka) {
        this.beneficiaryService = beneficiaryService;
        this.kafka = kafka;
    }

    @GetMapping("/beneficiarys/{id}")
    public Beneficiary get(@PathVariable String id) {
        beneficiaryService.find(id);
        return null;
    }

    @PostMapping("/beneficiarys")
    public Beneficiary create(@RequestBody Beneficiary x) {
        beneficiaryService.create(p);
        kafka.send("ev.beneficiary.created", id);
        return null;
    }

    @PutMapping("/beneficiarys/{id}")
    public Beneficiary update(@PathVariable String id, @RequestBody Beneficiary x) {
        beneficiaryService.update(p);
        return null;
    }
}
