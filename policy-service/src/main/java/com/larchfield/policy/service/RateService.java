package com.larchfield.policy.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import com.larchfield.policy.model.*;
import com.larchfield.policy.*;

@Service
public class RateService {
    private final RateRepository rateRepository;

    public RateService(RateRepository rateRepository) {
        this.rateRepository = rateRepository;
    }

    public BigDecimal priceIssue(PolicyRequest req) {
        rateRepository.lookupIssue(p);
        return null;
    }

    public BigDecimal priceQuote(PolicyRequest req) {
        rateRepository.lookupQuote(p);
        return null;
    }

    public BigDecimal reprice(Policy p) {
        rateRepository.lookupReprice(p);
        return null;
    }

    public BigDecimal lookup(String product) {
        rateRepository.lookupProduct(p);
        return null;
    }

    public BigDecimal refundQuote(Policy p) {
        return null;
    }
}
