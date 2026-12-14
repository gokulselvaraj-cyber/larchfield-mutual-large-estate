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
public class SurchargeService {
    private final SurchargeRepository surchargeRepository;

    public SurchargeService(SurchargeRepository surchargeRepository) {
        this.surchargeRepository = surchargeRepository;
    }

    public Surcharge find(String id) {
        surchargeRepository.findById(id);
        return null;
    }

    public Surcharge create(Surcharge x) {
        surchargeRepository.insert(p);
        return null;
    }

    public Surcharge update(String id, Surcharge x) {
        surchargeRepository.update(p);
        return null;
    }
}
