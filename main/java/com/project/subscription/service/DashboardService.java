package com.project.subscription.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.subscription.entity.SubscriptionPlan;
import com.project.subscription.repository.*;

import java.util.*;

@Service
public class DashboardService {

    @Autowired private UserRepository userRepo;
    @Autowired private PaymentRepository paymentRepo;
    @Autowired private SubscriptionRepository subscriptionRepo;
    @Autowired private SubscriptionPlanRepository planRepo;
    @Autowired private InvoiceRepository invoiceRepo;
    @Autowired private CouponRepository couponRepo;
    @Autowired private NotificationRepository notificationRepo;

    // ── Summary card counts ─────────────────────────────────────────────────
    public long getTotalUsers()         { return userRepo.count(); }
    public long getTotalPayments()      { return paymentRepo.count(); }
    public long getTotalSubscriptions() { return subscriptionRepo.count(); }
    public long getTotalPlans()         { return planRepo.count(); }
    public long getTotalInvoices()      { return invoiceRepo.count(); }
    public long getTotalCoupons()       { return couponRepo.count(); }

    public double getTotalRevenue() {
        return paymentRepo.findAll()
                .stream()
                .mapToDouble(p -> p.getAmount())
                .sum();
    }

    public List<?> getNotifications() {
        return notificationRepo.findAll();
    }

    // ── Monthly comparison data (for two-month grouped bar chart) ───────────
    public Map<String, Object> getMonthlyData(int month, int year) {
        Map<String, Object> data = new HashMap<>();

        Double revenue = paymentRepo.sumAmountByMonthAndYear(month, year);
        data.put("revenue",       revenue != null ? revenue : 0.0);
        data.put("payments",      paymentRepo.findByMonthAndYear(month, year).size());
        data.put("subscriptions", subscriptionRepo.countByMonthAndYear(month, year));

        return data;
    }

    // ── Decision chart: subscribers per plan for a given month ──────────────
    public List<Map<String, Object>> getPlanUserStats(int month, int year) {
        List<SubscriptionPlan> plans = planRepo.findAll();
        List<Map<String, Object>> stats = new ArrayList<>();

        for (SubscriptionPlan plan : plans) {
            Map<String, Object> stat = new HashMap<>();
            stat.put("planName", plan.getPlanName());
            stat.put("count", subscriptionRepo.countByPlanAndMonth(plan.getPlanId(), month, year));
            stats.add(stat);
        }
        return stats;
    }

    // ── Bar chart: per-plan sold counts for a given month ───────────────────
    public List<Map<String, Object>> getPlanComparisonData(int month, int year) {
        List<Object[]> rows = subscriptionRepo.countByMonthGroupByPlanName(month, year);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object[] row : rows) {
            Map<String, Object> map = new HashMap<>();
            map.put("planName", row[0]);
            map.put("count",    row[1]);
            result.add(map);
        }
        return result;
    }

    // ── Bar chart: ALL-TIME total subscriptions per plan (no month filter) ──────
    public List<Map<String, Object>> getTotalPlanStats() {
        List<Object[]> rows = subscriptionRepo.countAllGroupByPlanName();
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object[] row : rows) {
            Map<String, Object> map = new HashMap<>();
            map.put("planName", row[0]);
            map.put("count",    row[1]);
            result.add(map);
        }
        return result;
    }
}