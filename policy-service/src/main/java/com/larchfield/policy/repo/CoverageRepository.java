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
public class CoverageRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public CoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insertAll(List<Coverage> covers) {
        jdbc.update("INSERT INTO coverage (policy_no, cover_code, limit_amount) VALUES (?,?,?)", id);
    }

    public List<Coverage> findByPolicy(String policyNo) {
        jdbc.query("SELECT * FROM coverage WHERE policy_no = ?", ROW_MAPPER, id);
        return null;
    }
}
