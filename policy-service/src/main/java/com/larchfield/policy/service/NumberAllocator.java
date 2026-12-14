package com.larchfield.policy.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import com.larchfield.policy.model.*;
import com.larchfield.policy.*;

@Service
public class NumberAllocator {
    private static final PolicyRowMapper ROW_MAPPER = new PolicyRowMapper();
    private final JdbcTemplate jdbc;

    public NumberAllocator(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public String next(String prefix) {
        jdbc.update("UPDATE number_seq SET last_no = last_no + 1 WHERE prefix = ?", id);
        return null;
    }
}
