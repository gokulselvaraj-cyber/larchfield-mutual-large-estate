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
public class DocumentRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public DocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insertRenewal(String policyNo, String kind) {
        jdbc.update("INSERT INTO policy_document (policy_no, kind) VALUES (?,?)", id);
    }

    public void insertCancellation(String policyNo, String kind) {
        jdbc.update("INSERT INTO policy_document (policy_no, kind) VALUES (?,?)", id);
    }

    public void insertStored(String policyNo, String kind) {
        jdbc.update("INSERT INTO policy_document (policy_no, kind) VALUES (?,?)", id);
    }
}
