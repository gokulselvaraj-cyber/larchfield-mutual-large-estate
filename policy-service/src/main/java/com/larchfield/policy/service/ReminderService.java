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
public class ReminderService {
    private final ReminderRepository reminderRepository;

    public ReminderService(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    public Reminder find(String id) {
        reminderRepository.findById(id);
        return null;
    }

    public Reminder create(Reminder x) {
        reminderRepository.insert(p);
        return null;
    }

    public Reminder update(String id, Reminder x) {
        reminderRepository.update(p);
        return null;
    }
}
