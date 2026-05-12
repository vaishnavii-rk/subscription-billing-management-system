package com.project.subscription.controller;

import com.project.subscription.entity.Notification;
import com.project.subscription.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationRepository repository;

    @PostMapping
    public Notification create(@RequestBody Notification n) {
        return repository.save(n);
    }

    @GetMapping
    public List<Notification> getAll() {
        return repository.findAll();
    }
}