package com.project.subscription.repository;

import com.project.subscription.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {

    // Get all subscriptions for a specific user (subscriber portal)
    List<Subscription> findByUser_Id(int userId);

    // Count subscriptions per plan per month (for decision chart)
    @Query("SELECT COUNT(s) FROM Subscription s WHERE s.plan.planId = :planId AND MONTH(s.startDate) = :month AND YEAR(s.startDate) = :year")
    Long countByPlanAndMonth(@Param("planId") int planId, @Param("month") int month, @Param("year") int year);

    // Total subscriptions for a given month (monthly comparison chart)
    @Query("SELECT COUNT(s) FROM Subscription s WHERE MONTH(s.startDate) = :month AND YEAR(s.startDate) = :year")
    Long countByMonthAndYear(@Param("month") int month, @Param("year") int year);

    // ALL-TIME total subscriptions per plan (no month/year filter)
    @Query("SELECT COUNT(s) FROM Subscription s WHERE s.plan.planId = :planId")
    Long countAllByPlanId(@Param("planId") int planId);

    // GROUP BY plan name — all-time totals (deduplicates plans with same name)
    @Query("SELECT s.plan.planName, COUNT(s) FROM Subscription s GROUP BY s.plan.planName ORDER BY s.plan.planName")
    List<Object[]> countAllGroupByPlanName();

    // GROUP BY plan name — monthly totals (deduplicates plans with same name)
    @Query("SELECT s.plan.planName, COUNT(s) FROM Subscription s WHERE MONTH(s.startDate) = :month AND YEAR(s.startDate) = :year GROUP BY s.plan.planName ORDER BY s.plan.planName")
    List<Object[]> countByMonthGroupByPlanName(@Param("month") int month, @Param("year") int year);
}