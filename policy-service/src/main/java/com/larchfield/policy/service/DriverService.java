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
public class DriverService {
    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Driver find(String id) {
        driverRepository.findById(id);
        return null;
    }

    public Driver create(Driver x) {
        driverRepository.insert(p);
        return null;
    }

    public Driver update(String id, Driver x) {
        driverRepository.update(p);
        return null;
    }
}
