package com.example.demo.config;

import com.example.demo.service.importService.ImportService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ImportScheduler {

    private final ImportService importService;

    public ImportScheduler(ImportService importService) {
        this.importService = importService;
    }

    @Scheduled(cron = "0 15 */2 * * *")
    public void importPatientProfile() {
        System.out.println("Schedule enable");
        importService.runImport();
    }

}
