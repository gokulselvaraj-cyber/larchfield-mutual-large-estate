package com.larchfield.policy.repo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import com.larchfield.policy.model.*;
import com.larchfield.policy.*;

@Repository
public class AgentRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public AgentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Agent findById(String id) {
        jdbc.query("SELECT * FROM agent WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Agent x) {
        jdbc.update("INSERT INTO agent (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Agent x) {
        jdbc.update("UPDATE agent SET name = ?, status = ? WHERE id = ?", id);
    }
}
