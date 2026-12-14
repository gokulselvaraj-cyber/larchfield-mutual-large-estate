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
public class BranchRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public BranchRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Branch findById(String id) {
        jdbc.query("SELECT * FROM branch WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Branch x) {
        jdbc.update("INSERT INTO branch (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Branch x) {
        jdbc.update("UPDATE branch SET name = ?, status = ? WHERE id = ?", id);
    }
}
