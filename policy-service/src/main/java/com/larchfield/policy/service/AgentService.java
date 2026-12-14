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
public class AgentService {
    private final AgentRepository agentRepository;

    public AgentService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    public Agent find(String id) {
        agentRepository.findById(id);
        return null;
    }

    public Agent create(Agent x) {
        agentRepository.insert(p);
        return null;
    }

    public Agent update(String id, Agent x) {
        agentRepository.update(p);
        return null;
    }
}
