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
public class SurchargeController {
    private final SurchargeService surchargeService;
    private final KafkaTemplate kafka;

    public SurchargeController(SurchargeService surchargeService, KafkaTemplate kafka) {
        this.surchargeService = surchargeService;
        this.kafka = kafka;
    }

    @GetMapping("/surcharges/{id}")
    public Surcharge get(@PathVariable String id) {
        surchargeService.find(id);
        return null;
    }

    @PostMapping("/surcharges")
    public Surcharge create(@RequestBody Surcharge x) {
        surchargeService.create(p);
        kafka.send("ev.surcharge.created", id);
        return null;
    }

    @PutMapping("/surcharges/{id}")
    public Surcharge update(@PathVariable String id, @RequestBody Surcharge x) {
        surchargeService.update(p);
        return null;
    }
}
