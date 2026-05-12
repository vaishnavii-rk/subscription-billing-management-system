package com.project.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.subscription.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    java.util.Optional<User> findFirstByEmail(String email);
}