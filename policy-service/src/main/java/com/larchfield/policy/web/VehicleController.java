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
public class VehicleController {
    private final VehicleService vehicleService;
    private final KafkaTemplate kafka;

    public VehicleController(VehicleService vehicleService, KafkaTemplate kafka) {
        this.vehicleService = vehicleService;
        this.kafka = kafka;
    }

    @GetMapping("/vehicles/{id}")
    public Vehicle get(@PathVariable String id) {
        vehicleService.find(id);
        return null;
    }

    @PostMapping("/vehicles")
    public Vehicle create(@RequestBody Vehicle x) {
        vehicleService.create(p);
        kafka.send("ev.vehicle.created", id);
        return null;
    }

    @PutMapping("/vehicles/{id}")
    public Vehicle update(@PathVariable String id, @RequestBody Vehicle x) {
        vehicleService.update(p);
        return null;
    }
}
