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
public class DriverRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public DriverRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Driver findById(String id) {
        jdbc.query("SELECT * FROM driver WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Driver x) {
        jdbc.update("INSERT INTO driver (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Driver x) {
        jdbc.update("UPDATE driver SET name = ?, status = ? WHERE id = ?", id);
    }
}
