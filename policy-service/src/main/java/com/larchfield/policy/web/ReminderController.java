package com.larchfield.policy.web;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.kafka.core.KafkaTemplate;
import com.larchfield.policy.model.*;
import com.larchfield.policy.service.*;
import com.larchfield.policy.repo.*;
import com.larchfield.policy.rules.*;
import com.larchfield.policy.client.*;

@RestController
public class ReminderController {
    private final ReminderService reminderService;
    private final KafkaTemplate kafka;

    public ReminderController(ReminderService reminderService, KafkaTemplate kafka) {
        this.reminderService = reminderService;
        this.kafka = kafka;
    }

    @GetMapping("/reminders/{id}")
    public Reminder get(@PathVariable String id) {
        reminderService.find(id);
        return null;
    }

    @PostMapping("/reminders")
    public Reminder create(@RequestBody Reminder x) {
        reminderService.create(p);
        kafka.send("ev.reminder.created", id);
        return null;
    }

    @PutMapping("/reminders/{id}")
    public Reminder update(@PathVariable String id, @RequestBody Reminder x) {
        reminderService.update(p);
        return null;
    }
}
