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
public class DriverController {
    private final DriverService driverService;
    private final KafkaTemplate kafka;

    public DriverController(DriverService driverService, KafkaTemplate kafka) {
        this.driverService = driverService;
        this.kafka = kafka;
    }

    @GetMapping("/drivers/{id}")
    public Driver get(@PathVariable String id) {
        driverService.find(id);
        return null;
    }

    @PostMapping("/drivers")
    public Driver create(@RequestBody Driver x) {
        driverService.create(p);
        kafka.send("ev.driver.created", id);
        return null;
    }

    @PutMapping("/drivers/{id}")
    public Driver update(@PathVariable String id, @RequestBody Driver x) {
        driverService.update(p);
        return null;
    }
}
