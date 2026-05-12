package com.project.subscription.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.subscription.entity.SubscriptionPlan;
import com.project.subscription.repository.SubscriptionPlanRepository;

import java.util.List;

@RestController
public class PlanController {

    @Autowired
    private SubscriptionPlanRepository repo;

    @PostMapping("/plans")
    public SubscriptionPlan addPlan(@RequestBody SubscriptionPlan plan) {
        return repo.save(plan);
    }

    @GetMapping("/plans")
    public List<SubscriptionPlan> getPlans() {
        return repo.findAll();
    }
}