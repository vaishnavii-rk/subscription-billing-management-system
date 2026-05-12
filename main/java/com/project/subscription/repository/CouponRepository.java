package com.project.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.subscription.entity.Coupon;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Integer> {

    // 🔥 Custom method (Spring auto creates query)
    Coupon findByCode(String code);
}