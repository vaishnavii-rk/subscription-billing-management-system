package com.project.subscription.repository;

import com.project.subscription.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    // Monthly payment records
    @Query("SELECT p FROM Payment p WHERE MONTH(p.paymentDate) = :month AND YEAR(p.paymentDate) = :year")
    List<Payment> findByMonthAndYear(@Param("month") int month, @Param("year") int year);

    // Monthly revenue sum
    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE MONTH(p.paymentDate) = :month AND YEAR(p.paymentDate) = :year")
    Double sumAmountByMonthAndYear(@Param("month") int month, @Param("year") int year);

    // Subscriber payment history via subscription -> user FK
    List<Payment> findBySubscription_User_Id(int userId);
}