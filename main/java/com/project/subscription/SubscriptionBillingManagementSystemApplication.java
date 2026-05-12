package com.project.subscription;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class SubscriptionBillingManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SubscriptionBillingManagementSystemApplication.class, args);
    }
}