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
public class QuoteController {
    private final PolicyValidator policyValidator;
    private final RateService rateService;
    private final QuoteRepository quoteRepository;

    public QuoteController(PolicyValidator policyValidator, RateService rateService, QuoteRepository quoteRepository) {
        this.policyValidator = policyValidator;
        this.rateService = rateService;
        this.quoteRepository = quoteRepository;
    }

    @PostMapping("/quotes")
    public Quote create(@RequestBody PolicyRequest req) {
        policyValidator.validateQuote(req);
        rateService.priceQuote(req);
        quoteRepository.insert(p);
        return null;
    }

    @GetMapping("/quotes/{id}")
    public Quote get(@PathVariable String id) {
        quoteRepository.findById(id);
        return null;
    }
}
