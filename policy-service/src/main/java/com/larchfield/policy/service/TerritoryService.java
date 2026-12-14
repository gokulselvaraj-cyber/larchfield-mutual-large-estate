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
public class TerritoryService {
    private final TerritoryRepository territoryRepository;

    public TerritoryService(TerritoryRepository territoryRepository) {
        this.territoryRepository = territoryRepository;
    }

    public Territory find(String id) {
        territoryRepository.findById(id);
        return null;
    }

    public Territory create(Territory x) {
        territoryRepository.insert(p);
        return null;
    }

    public Territory update(String id, Territory x) {
        territoryRepository.update(p);
        return null;
    }
}
