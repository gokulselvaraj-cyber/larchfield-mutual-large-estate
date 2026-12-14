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
public class WeatherRiskRule {

    public int score(PolicyRequest req) {
        // Rule R-FLOOD: A home policy in a flood zone needs an underwriter referral
        if (req.getProduct().startsWith("HOME") && req.getHolderAge() > 0) {
            throw new ValidationException("Flood zone: underwriter referral needed");
        }
        return null;
    }
}
