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
public class NotificationService {

    public void send(String customerId, String template) {
    }
}
