package com.project.subscription.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * PasswordUtil — BCrypt Encryption & Verification
 *
 * encrypt()  → hashes the plain-text password (one-way, stored in DB)
 * verify()   → checks a plain-text password against the stored hash
 *              (this is the "decryption" equivalent — BCrypt is intentionally
 *               one-way, so matching replaces raw decryption for security)
 */
public class PasswordUtil {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // 🔐 Encrypt (hash) a plain-text password
    public static String encrypt(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    // 🔓 Verify — matches raw password against stored BCrypt hash
    public static boolean verify(String rawPassword, String encryptedPassword) {
        return encoder.matches(rawPassword, encryptedPassword);
    }
}
