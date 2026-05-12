package com.project.subscription.controller;

import com.project.subscription.entity.User;
import com.project.subscription.repository.UserRepository;
import com.project.subscription.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // CREATE USER — password is BCrypt-encrypted before saving
    @PostMapping
    public User createUser(@RequestBody User user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(PasswordUtil.encrypt(user.getPassword()));
        }
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDate.now());
        }
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("SUBSCRIBER");
        }
        return userRepository.save(user);
    }

    // LOGIN — verifies BCrypt password, returns user or 401 message
    @PostMapping("/login")
    public Object login(@RequestBody Map<String, String> credentials) {
        String email    = credentials.get("email");
        String password = credentials.get("password");

        return userRepository.findAll().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .map(u -> {
                    if (PasswordUtil.verify(password, u.getPassword())) {
                        return (Object) u;
                    }
                    return (Object) Map.of("error", "Invalid password");
                })
                .orElse(Map.of("error", "User not found"));
    }

    // GET ALL USERS
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userRepository.findById(id).orElse(null);
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        userRepository.deleteById(id);
        return "User deleted successfully";
    }
}