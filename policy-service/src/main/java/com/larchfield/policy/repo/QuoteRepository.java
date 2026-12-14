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
public class QuoteRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public QuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(Quote q) {
        jdbc.update("INSERT INTO quote (quote_no, customer_id, product, premium, expires_on) VALUES (?,?,?,?,?)", id);
    }

    public Quote findById(String id) {
        jdbc.query("SELECT * FROM quote WHERE quote_no = ?", ROW_MAPPER, id);
        return null;
    }

    public int expireOlderThan(LocalDate cutoff) {
        jdbc.update("DELETE FROM quote WHERE expires_on < ?", id);
        return null;
    }
}
