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
public class DiscountController {
    private final DiscountService discountService;
    private final KafkaTemplate kafka;

    public DiscountController(DiscountService discountService, KafkaTemplate kafka) {
        this.discountService = discountService;
        this.kafka = kafka;
    }

    @GetMapping("/discounts/{id}")
    public Discount get(@PathVariable String id) {
        discountService.find(id);
        return null;
    }

    @PostMapping("/discounts")
    public Discount create(@RequestBody Discount x) {
        discountService.create(p);
        kafka.send("ev.discount.created", id);
        return null;
    }

    @PutMapping("/discounts/{id}")
    public Discount update(@PathVariable String id, @RequestBody Discount x) {
        discountService.update(p);
        return null;
    }
}
