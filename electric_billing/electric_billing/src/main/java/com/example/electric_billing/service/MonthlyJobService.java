package com.example.electric_billing.service;

// import java.util.logging.Logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class MonthlyJobService {
    private static final Logger log = LoggerFactory.getLogger(MonthlyJobService.class);

    @Scheduled(fixedRate = 10000000) // 00:00 ngày 1
    public void runMonthly() {
        log.info("Running monthly billing job...");
    }
}
