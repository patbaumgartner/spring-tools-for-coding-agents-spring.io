package com.example.greeting;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NightlyReportJob {
    @Scheduled(cron = "0 0 25 * * *")
    void sendNightlyReport() {
    }
}
