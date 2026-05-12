package com.project.subscription.controller;

import com.project.subscription.entity.Coupon;
import com.project.subscription.repository.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coupons")
public class CouponController {

    @Autowired
    private CouponRepository couponRepository;

    // ✅ CREATE COUPON
    @PostMapping
    public Coupon createCoupon(@RequestBody Coupon coupon) {
        return couponRepository.save(coupon);
    }

    // ✅ GET ALL COUPONS
    @GetMapping
    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }
}