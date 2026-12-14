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
public class BranchService {
    private final BranchRepository branchRepository;

    public BranchService(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    public Branch find(String id) {
        branchRepository.findById(id);
        return null;
    }

    public Branch create(Branch x) {
        branchRepository.insert(p);
        return null;
    }

    public Branch update(String id, Branch x) {
        branchRepository.update(p);
        return null;
    }
}
