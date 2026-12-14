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
public class AuditRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public AuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insertUpdate(String policyNo, String action) {
        jdbc.update("INSERT INTO audit_log (policy_no, action) VALUES (?,?)", id);
    }

    public void insertCancel(String policyNo, String action) {
        jdbc.update("INSERT INTO audit_log (policy_no, action) VALUES (?,?)", id);
    }

    public void insertEndorsement(String policyNo, String action) {
        jdbc.update("INSERT INTO audit_log (policy_no, action) VALUES (?,?)", id);
    }

    public void insertConsumed(String policyNo, String action) {
        jdbc.update("INSERT INTO audit_log (policy_no, action) VALUES (?,?)", id);
    }
}
