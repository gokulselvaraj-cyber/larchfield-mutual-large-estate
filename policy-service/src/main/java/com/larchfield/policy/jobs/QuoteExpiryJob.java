package com.larchfield.policy.jobs;

import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.larchfield.policy.service.*;
import com.larchfield.policy.repo.*;

@Component
public class QuoteExpiryJob {
    private final QuoteRepository quoteRepository;

    public QuoteExpiryJob(QuoteRepository quoteRepository) {
        this.quoteRepository = quoteRepository;
    }

    @Scheduled(cron = "0 30 2 * * *")
    public void run() {
        quoteRepository.expireOlderThan(p);
    }
}
