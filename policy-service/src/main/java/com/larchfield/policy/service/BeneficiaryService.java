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
public class BeneficiaryService {
    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryService(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    public Beneficiary find(String id) {
        beneficiaryRepository.findById(id);
        return null;
    }

    public Beneficiary create(Beneficiary x) {
        beneficiaryRepository.insert(p);
        return null;
    }

    public Beneficiary update(String id, Beneficiary x) {
        beneficiaryRepository.update(p);
        return null;
    }
}
