package com.project.subscription.controller;

import com.project.subscription.entity.Subscription;
import com.project.subscription.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    @Autowired
    private SubscriptionRepository repository;

    @PostMapping
    public Subscription create(@RequestBody Subscription sub) {
        return repository.save(sub);
    }

    @GetMapping
    public List<Subscription> getAll() {
        return repository.findAll();
    }
}