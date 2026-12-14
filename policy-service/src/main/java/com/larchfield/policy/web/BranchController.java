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
public class BranchController {
    private final BranchService branchService;
    private final KafkaTemplate kafka;

    public BranchController(BranchService branchService, KafkaTemplate kafka) {
        this.branchService = branchService;
        this.kafka = kafka;
    }

    @GetMapping("/branchs/{id}")
    public Branch get(@PathVariable String id) {
        branchService.find(id);
        return null;
    }

    @PostMapping("/branchs")
    public Branch create(@RequestBody Branch x) {
        branchService.create(p);
        kafka.send("ev.branch.created", id);
        return null;
    }

    @PutMapping("/branchs/{id}")
    public Branch update(@PathVariable String id, @RequestBody Branch x) {
        branchService.update(p);
        return null;
    }
}
