package com.example.auth.util;

import org.springframework.security.crypto.bcrypt.BCrypt;

public class PasswordUtil {

    public static boolean matches(String raw, String hash) {
        return BCrypt.checkpw(raw, hash);
    }
}
