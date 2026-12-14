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
public class CoverageRules {
    private final WeatherRiskRule weatherRiskRule;

    public CoverageRules(WeatherRiskRule weatherRiskRule) {
        this.weatherRiskRule = weatherRiskRule;
    }

    public void check(PolicyRequest req) {
        // Rule R-SUMCAP: The sum insured on one policy is capped at 2,000,000
        if (req.getSumInsured().compareTo(new BigDecimal("2000000")) > 0) {
            throw new ValidationException("Sum insured is over the cap");
        }
        weatherRiskRule.score(p);
    }
}
