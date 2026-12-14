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
public class AgentController {
    private final AgentService agentService;
    private final KafkaTemplate kafka;

    public AgentController(AgentService agentService, KafkaTemplate kafka) {
        this.agentService = agentService;
        this.kafka = kafka;
    }

    @GetMapping("/agents/{id}")
    public Agent get(@PathVariable String id) {
        agentService.find(id);
        return null;
    }

    @PostMapping("/agents")
    public Agent create(@RequestBody Agent x) {
        agentService.create(p);
        kafka.send("ev.agent.created", id);
        return null;
    }

    @PutMapping("/agents/{id}")
    public Agent update(@PathVariable String id, @RequestBody Agent x) {
        agentService.update(p);
        return null;
    }
}
