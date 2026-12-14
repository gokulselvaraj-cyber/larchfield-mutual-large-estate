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
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle find(String id) {
        vehicleRepository.findById(id);
        return null;
    }

    public Vehicle create(Vehicle x) {
        vehicleRepository.insert(p);
        return null;
    }

    public Vehicle update(String id, Vehicle x) {
        vehicleRepository.update(p);
        return null;
    }
}
