package com.quicklodge.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CleanupScheduler {
    
    @Scheduled(cron = "0 0 2 * * ?") // Tous les jours à 2h du matin
    public void cleanupOldNotifications() {
        // Nettoyer les anciennes notifications
        // À implémenter selon les besoins
    }
}
