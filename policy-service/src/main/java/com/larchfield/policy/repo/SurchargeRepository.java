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
public class SurchargeRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public SurchargeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Surcharge findById(String id) {
        jdbc.query("SELECT * FROM surcharge WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Surcharge x) {
        jdbc.update("INSERT INTO surcharge (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Surcharge x) {
        jdbc.update("UPDATE surcharge SET name = ?, status = ? WHERE id = ?", id);
    }
}
