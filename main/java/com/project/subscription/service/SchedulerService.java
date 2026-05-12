package com.project.subscription.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.project.subscription.entity.Subscription;
import com.project.subscription.repository.SubscriptionRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class SchedulerService {

    @Autowired
    private SubscriptionRepository subscriptionRepo;

    @Autowired
    private NotificationService notificationService;

    // 🔥 RUNS EVERY DAY AT 9 AM
    @Scheduled(cron = "0 0 9 * * ?")
    public void checkExpiredSubscriptions() {

        List<Subscription> subs = subscriptionRepo.findAll();

        for (Subscription sub : subs) {

            if (sub.getEndDate() != null &&
                sub.getEndDate().isBefore(LocalDate.now())) {

                // ✅ Send simple notification
                notificationService.saveNotification(
                        createNotification("Subscription expired!")
                );

                System.out.println("Expired Notification Sent");
            }
        }
    }

    // Helper method
    private com.project.subscription.entity.Notification createNotification(String msg) {
        com.project.subscription.entity.Notification n =
                new com.project.subscription.entity.Notification();
        n.setMessage(msg);
        return n;
    }
}