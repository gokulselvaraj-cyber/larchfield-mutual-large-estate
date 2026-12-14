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
public class DocumentController {
    private final DocumentService documentService;
    private final KafkaTemplate kafka;

    public DocumentController(DocumentService documentService, KafkaTemplate kafka) {
        this.documentService = documentService;
        this.kafka = kafka;
    }

    @PostMapping("/policies/{id}/documents")
    public void store(@PathVariable String id, @RequestParam String kind) {
        documentService.store(p);
        kafka.send("policy.document.stored", id);
    }
}
