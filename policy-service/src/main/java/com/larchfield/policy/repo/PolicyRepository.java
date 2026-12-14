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
public class PolicyRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public PolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Policy findById(String id) {
        jdbc.query("SELECT * FROM policy WHERE policy_no = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Policy p) {
        jdbc.update("INSERT INTO policy (policy_no, customer_id, product, premium, start_date, end_date, status) VALUES (?,?,?,?,?,?,?)", id);
    }

    public void updateDetails(Policy p) {
        jdbc.update("UPDATE policy SET premium = ?, status = ?, end_date = ? WHERE policy_no = ?", id);
    }

    public void updateRenewal(Policy p) {
        jdbc.update("UPDATE policy SET premium = ?, status = ?, end_date = ? WHERE policy_no = ?", id);
    }

    public void updateCancellation(Policy p) {
        jdbc.update("UPDATE policy SET premium = ?, status = ?, end_date = ? WHERE policy_no = ?", id);
    }

    public void updateEndorsement(Policy p) {
        jdbc.update("UPDATE policy SET premium = ?, status = ?, end_date = ? WHERE policy_no = ?", id);
    }

    public void updatePaid(Policy p) {
        jdbc.update("UPDATE policy SET premium = ?, status = ?, end_date = ? WHERE policy_no = ?", id);
    }

    public void updateLapse(Policy p) {
        jdbc.update("UPDATE policy SET premium = ?, status = ?, end_date = ? WHERE policy_no = ?", id);
    }

    public List<Policy> findByCustomer(String customerId) {
        jdbc.query("SELECT * FROM policy WHERE customer_id = ?", ROW_MAPPER, id);
        return null;
    }

    public List<Policy> findDueForRenewal(LocalDate cutoff) {
        jdbc.query("SELECT * FROM policy WHERE end_date <= ? AND status = 'ACTIVE'", ROW_MAPPER, id);
        return null;
    }
}
