package com.project.subscription.service;

import com.project.subscription.entity.*;
import com.project.subscription.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriberService {

    @Autowired private SubscriptionPlanRepository planRepo;
    @Autowired private SubscriptionRepository subscriptionRepo;
    @Autowired private PaymentRepository paymentRepo;
    @Autowired private UserRepository userRepo;

    // All active plans for subscriber to browse
    public List<SubscriptionPlan> getAllActivePlans() {
        return planRepo.findAll()
                .stream()
                .filter(SubscriptionPlan::isActive)
                .toList();
    }

    // Subscribe a user to a plan — creates Subscription + Payment record
    public Subscription subscribe(int userId, int planId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        SubscriptionPlan plan = planRepo.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found: " + planId));

        // Create subscription
        Subscription sub = new Subscription();
        sub.setUser(user);
        sub.setPlan(plan);
        sub.setStartDate(LocalDate.now());
        sub.setEndDate(LocalDate.now().plusDays(plan.getDuration()));
        sub.setStatus("ACTIVE");
        Subscription saved = subscriptionRepo.save(sub);

        // Auto-create payment record
        Payment payment = new Payment();
        payment.setSubscription(saved);
        payment.setAmount(plan.getPrice());
        payment.setPaymentDate(LocalDate.now());
        payment.setStatus("SUCCESS");
        payment.setPaymentMethod("UPI");
        payment.setTransactionId("TXN" + System.currentTimeMillis());
        paymentRepo.save(payment);

        return saved;
    }

    // Subscriber's full payment history
    public List<Payment> getPaymentHistory(int userId) {
        return paymentRepo.findBySubscription_User_Id(userId);
    }

    // Subscriber's active subscriptions
    public List<Subscription> getMySubscriptions(int userId) {
        return subscriptionRepo.findByUser_Id(userId);
    }

    // Look up a user by ID (to display name etc.)
    public User getUserById(int userId) {
        return userRepo.findById(userId).orElse(null);
    }
}
