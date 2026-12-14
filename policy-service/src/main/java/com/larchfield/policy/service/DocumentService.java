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
public class DocumentService {
    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public void issueRenewal(Policy p) {
        documentRepository.insertRenewal(p);
    }

    public void issueCancellation(Policy p) {
        documentRepository.insertCancellation(p);
    }

    public void store(String policyNo, String kind) {
        documentRepository.insertStored(p);
    }
}
