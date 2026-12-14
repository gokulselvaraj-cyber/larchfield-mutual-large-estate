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
public class PropertyController {
    private final PropertyService propertyService;
    private final KafkaTemplate kafka;

    public PropertyController(PropertyService propertyService, KafkaTemplate kafka) {
        this.propertyService = propertyService;
        this.kafka = kafka;
    }

    @GetMapping("/propertys/{id}")
    public Property get(@PathVariable String id) {
        propertyService.find(id);
        return null;
    }

    @PostMapping("/propertys")
    public Property create(@RequestBody Property x) {
        propertyService.create(p);
        kafka.send("ev.property.created", id);
        return null;
    }

    @PutMapping("/propertys/{id}")
    public Property update(@PathVariable String id, @RequestBody Property x) {
        propertyService.update(p);
        return null;
    }
}
