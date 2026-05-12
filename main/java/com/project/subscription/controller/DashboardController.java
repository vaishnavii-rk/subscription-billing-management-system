package com.project.subscription.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.project.subscription.service.DashboardService;
import com.project.subscription.repository.UserRepository;
import com.project.subscription.repository.SubscriptionPlanRepository;
import com.project.subscription.repository.PaymentRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DashboardController {

    @Autowired private DashboardService dashboardService;
    @Autowired private UserRepository userRepo;
    @Autowired private SubscriptionPlanRepository planRepo;
    @Autowired private PaymentRepository paymentRepo;

    private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        @RequestParam String role,
                        RedirectAttributes ra) {
        if ("admin".equals(role)) {
            // Simple admin bypass (no DB lookup needed for admin)
            return "redirect:/dashboard";
        }
        // Subscriber: find by email
        Optional<com.project.subscription.entity.User> optUser = userRepo.findFirstByEmail(email.trim());
        if (optUser.isEmpty()) {
            ra.addFlashAttribute("loginError", "No account found with that email.");
            return "redirect:/";
        }
        com.project.subscription.entity.User user = optUser.get();
        // Demo-friendly check: accept "password123" (the universal demo password)
        // Also try BCrypt match as fallback for any real hashed passwords
        boolean passwordOk = "password123".equals(password);
        if (!passwordOk) {
            try { passwordOk = bcrypt.matches(password, user.getPassword()); } catch (Exception ignored) {}
        }
        if (!passwordOk) {
            ra.addFlashAttribute("loginError", "Incorrect password. Hint: use password123");
            return "redirect:/";
        }
        return "redirect:/subscriber/home?userId=" + user.getId();
    }

    @GetMapping("/dashboard")
    public String dashboard(
            Model model,
            @RequestParam(defaultValue = "1")  int month1,
            @RequestParam(defaultValue = "3")  int month2,
            @RequestParam(defaultValue = "2025") int year) {

        // ── Summary cards ────────────────────────────────────────────────────
        model.addAttribute("totalUsers",         dashboardService.getTotalUsers());
        model.addAttribute("totalRevenue",        dashboardService.getTotalRevenue());
        model.addAttribute("totalPayments",       dashboardService.getTotalPayments());
        model.addAttribute("totalSubscriptions",  dashboardService.getTotalSubscriptions());
        model.addAttribute("totalPlans",          dashboardService.getTotalPlans());
        model.addAttribute("totalInvoices",       dashboardService.getTotalInvoices());
        model.addAttribute("totalCoupons",        dashboardService.getTotalCoupons());
        model.addAttribute("notifications",       dashboardService.getNotifications());

        // ── Monthly comparison (two months) ──────────────────────────────────
        Map<String, Object> m1Data = dashboardService.getMonthlyData(month1, year);
        Map<String, Object> m2Data = dashboardService.getMonthlyData(month2, year);
        model.addAttribute("month1", month1);
        model.addAttribute("month2", month2);
        model.addAttribute("year",   year);
        model.addAttribute("m1Revenue",       m1Data.get("revenue"));
        model.addAttribute("m1Payments",      m1Data.get("payments"));
        model.addAttribute("m1Subscriptions", m1Data.get("subscriptions"));
        model.addAttribute("m2Revenue",       m2Data.get("revenue"));
        model.addAttribute("m2Payments",      m2Data.get("payments"));
        model.addAttribute("m2Subscriptions", m2Data.get("subscriptions"));

        // ── Decision chart: plan-user stats (uses month2 as "current month") ─
        List<Map<String, Object>> planStats = dashboardService.getPlanUserStats(month2, year);
        model.addAttribute("planStats", planStats);

        // ── Bar chart: per-plan counts for BOTH months (for plan comparison bar chart) ─
        List<Map<String, Object>> m1PlanStats = dashboardService.getPlanComparisonData(month1, year);
        List<Map<String, Object>> m2PlanStats = dashboardService.getPlanComparisonData(month2, year);
        model.addAttribute("m1PlanStats", m1PlanStats);
        model.addAttribute("m2PlanStats", m2PlanStats);

        // ── All-time total subscriptions per plan (always shows real DB data) ─────
        model.addAttribute("totalPlanStats", dashboardService.getTotalPlanStats());

        // ── Admin tables data ────────────────────────────────────────────────
        model.addAttribute("allUsers", userRepo.findAll());
        model.addAttribute("allPlans", planRepo.findAll());
        model.addAttribute("allPayments", paymentRepo.findAll());

        return "dashboard";
    }
}