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
public class ReminderRepository {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public ReminderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Reminder findById(String id) {
        jdbc.query("SELECT * FROM reminder WHERE id = ?", ROW_MAPPER, id);
        return null;
    }

    public void insert(Reminder x) {
        jdbc.update("INSERT INTO reminder (id, name, status) VALUES (?,?,?)", id);
    }

    public void update(Reminder x) {
        jdbc.update("UPDATE reminder SET name = ?, status = ? WHERE id = ?", id);
    }
}
