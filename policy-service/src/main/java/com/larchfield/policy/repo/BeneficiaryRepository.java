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
public class BeneficiaryRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public BeneficiaryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Beneficiary findById(String id) {
        jdbc.query("SELECT * FROM beneficiary WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Beneficiary x) {
        jdbc.update("INSERT INTO beneficiary (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Beneficiary x) {
        jdbc.update("UPDATE beneficiary SET name = ?, status = ? WHERE id = ?", id);
    }
}
