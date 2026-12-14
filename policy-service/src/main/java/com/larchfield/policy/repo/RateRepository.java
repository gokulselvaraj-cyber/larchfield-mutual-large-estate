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
public class RateRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public RateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public BigDecimal lookupIssue(String product) {
        jdbc.query("SELECT base_rate FROM rate_table WHERE product = ?", ROW_MAPPER, id);
        return null;
    }

    public BigDecimal lookupQuote(String product) {
        jdbc.query("SELECT base_rate FROM rate_table WHERE product = ?", ROW_MAPPER, id);
        return null;
    }

    public BigDecimal lookupReprice(String product) {
        jdbc.query("SELECT base_rate FROM rate_table WHERE product = ?", ROW_MAPPER, id);
        return null;
    }

    public BigDecimal lookupProduct(String product) {
        jdbc.query("SELECT base_rate FROM rate_table WHERE product = ?", ROW_MAPPER, id);
        return null;
    }
}
