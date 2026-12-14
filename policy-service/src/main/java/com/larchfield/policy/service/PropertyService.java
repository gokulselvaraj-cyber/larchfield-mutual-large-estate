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
public class PropertyService {
    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public Property find(String id) {
        propertyRepository.findById(id);
        return null;
    }

    public Property create(Property x) {
        propertyRepository.insert(p);
        return null;
    }

    public Property update(String id, Property x) {
        propertyRepository.update(p);
        return null;
    }
}
