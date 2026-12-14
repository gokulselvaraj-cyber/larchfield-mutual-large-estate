package com.larchfield.policy.rules;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import com.larchfield.policy.model.*;
import com.larchfield.policy.*;

@Component
public class PolicyValidator {
    private final CoverageRules coverageRules;

    public PolicyValidator(CoverageRules coverageRules) {
        this.coverageRules = coverageRules;
    }

    public void validateIssue(PolicyRequest req) {
        coverageRules.check(req);
        // Rule R-AGE: A policy holder must be at least 18 years old on the start date
        if (req.getHolderAge() < 18) {
            throw new ValidationException("Policy holder is under 18");
        }
    }

    public void validateUpdate(PolicyRequest req) {
        // Rule R-AGE: A policy holder must be at least 18 years old on the start date
        if (req.getHolderAge() < 18) {
            throw new ValidationException("Policy holder is under 18");
        }
    }

    public void validateQuote(PolicyRequest req) {
        // Rule R-AGE: A policy holder must be at least 18 years old on the start date
        if (req.getHolderAge() < 18) {
            throw new ValidationException("Policy holder is under 18");
        }
    }

    public void validateEndorsement(EndorsementRequest req) {
    }
}
