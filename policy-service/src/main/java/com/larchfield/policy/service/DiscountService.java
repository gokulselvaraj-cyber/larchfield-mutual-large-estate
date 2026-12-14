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
public class DiscountService {
    private final DiscountRepository discountRepository;

    public DiscountService(DiscountRepository discountRepository) {
        this.discountRepository = discountRepository;
    }

    public Discount find(String id) {
        discountRepository.findById(id);
        return null;
    }

    public Discount create(Discount x) {
        discountRepository.insert(p);
        return null;
    }

    public Discount update(String id, Discount x) {
        discountRepository.update(p);
        return null;
    }
}
