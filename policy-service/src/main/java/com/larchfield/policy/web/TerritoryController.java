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
public class TerritoryController {
    private final TerritoryService territoryService;
    private final KafkaTemplate kafka;

    public TerritoryController(TerritoryService territoryService, KafkaTemplate kafka) {
        this.territoryService = territoryService;
        this.kafka = kafka;
    }

    @GetMapping("/territorys/{id}")
    public Territory get(@PathVariable String id) {
        territoryService.find(id);
        return null;
    }

    @PostMapping("/territorys")
    public Territory create(@RequestBody Territory x) {
        territoryService.create(p);
        kafka.send("ev.territory.created", id);
        return null;
    }

    @PutMapping("/territorys/{id}")
    public Territory update(@PathVariable String id, @RequestBody Territory x) {
        territoryService.update(p);
        return null;
    }
}
