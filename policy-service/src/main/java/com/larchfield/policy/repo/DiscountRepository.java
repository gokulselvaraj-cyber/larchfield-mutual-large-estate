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
public class DiscountRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public DiscountRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Discount findById(String id) {
        jdbc.query("SELECT * FROM discount WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Discount x) {
        jdbc.update("INSERT INTO discount (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Discount x) {
        jdbc.update("UPDATE discount SET name = ?, status = ? WHERE id = ?", id);
    }
}
