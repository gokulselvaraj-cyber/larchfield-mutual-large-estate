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
public class PropertyRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public PropertyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Property findById(String id) {
        jdbc.query("SELECT * FROM property WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Property x) {
        jdbc.update("INSERT INTO property (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Property x) {
        jdbc.update("UPDATE property SET name = ?, status = ? WHERE id = ?", id);
    }
}
