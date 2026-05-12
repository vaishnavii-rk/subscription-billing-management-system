package com.project.subscription.controller;

import com.project.subscription.entity.*;
import com.project.subscription.repository.SubscriptionPlanRepository;
import com.project.subscription.repository.UserRepository;
import com.project.subscription.service.SubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subscriber")
public class SubscriberController {

    @Autowired private SubscriberService subscriberService;
    @Autowired private UserRepository userRepo;
    @Autowired private SubscriptionPlanRepository planRepo;

    // ── Subscriber Home ──────────────────────────────────────────────────────
    @GetMapping("/home")
    public String home(@RequestParam(defaultValue = "1") int userId, Model model) {
        User user = subscriberService.getUserById(userId);
        var subscriptions = subscriberService.getMySubscriptions(userId);
        long activeCount = subscriptions.stream().filter(s -> "ACTIVE".equals(s.getStatus())).count();
        model.addAttribute("user",          user);
        model.addAttribute("userId",        userId);
        model.addAttribute("subscriptions", subscriptions);
        model.addAttribute("activeCount",   activeCount);
        return "subscriber-home";
    }

    // ── Browse Plans ─────────────────────────────────────────────────────────
    @GetMapping("/plans")
    public String plans(@RequestParam(defaultValue = "1") int userId, Model model) {
        model.addAttribute("plans", subscriberService.getAllActivePlans());
        model.addAttribute("userId", userId);
        return "subscriber-plans";
    }

    // ── Subscribe to a Plan ──────────────────────────────────────────────────
    @PostMapping("/subscribe")
    public String subscribe(@RequestParam int userId, @RequestParam int planId) {
        subscriberService.subscribe(userId, planId);
        return "redirect:/subscriber/payments?userId=" + userId;
    }

    // ── Payment History ──────────────────────────────────────────────────────
    @GetMapping("/payments")
    public String payments(@RequestParam(defaultValue = "1") int userId, Model model) {
        var payments = subscriberService.getPaymentHistory(userId);
        double totalSpent = payments.stream().mapToDouble(p -> p.getAmount()).sum();
        model.addAttribute("payments",   payments);
        model.addAttribute("totalSpent", totalSpent);
        model.addAttribute("userId",     userId);
        model.addAttribute("user",       subscriberService.getUserById(userId));
        return "subscriber-payments";
    }
}
