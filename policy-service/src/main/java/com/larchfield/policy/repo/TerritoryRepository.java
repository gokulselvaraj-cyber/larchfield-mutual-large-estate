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
public class TerritoryRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public TerritoryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Territory findById(String id) {
        jdbc.query("SELECT * FROM territory WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Territory x) {
        jdbc.update("INSERT INTO territory (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Territory x) {
        jdbc.update("UPDATE territory SET name = ?, status = ? WHERE id = ?", id);
    }
}
