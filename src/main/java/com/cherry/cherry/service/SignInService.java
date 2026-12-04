
package com.cherry.cherry.service;

import org.springframework.stereotype.Service;

@Service
public class SignInService {

    public String signIn(String username, String password) {

        if (username == null || username.isBlank()) {
            return "Username is required";
        }

        if (password == null || password.isBlank()) {
            return "Password is required";
        }

        if (username.equals("chandu") && password.equals("123456")) {
            return "Login successful";
        }

        return "Invalid username or password";
    }
}
