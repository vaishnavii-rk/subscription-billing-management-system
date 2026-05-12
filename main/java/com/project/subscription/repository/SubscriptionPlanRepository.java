package com.project.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.subscription.entity.SubscriptionPlan;

public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Integer> {
}