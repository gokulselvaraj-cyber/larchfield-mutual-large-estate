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
public class CoverageController {
    private final CoverageRepository coverageRepository;

    public CoverageController(CoverageRepository coverageRepository) {
        this.coverageRepository = coverageRepository;
    }

    @GetMapping("/policies/{id}/coverages")
    public List<Coverage> list(@PathVariable String id) {
        coverageRepository.findByPolicy(p);
        return null;
    }
}
