
package com.cherry.cherry.controller;

import com.cherry.cherry.service.SignInService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class SignInController {

    private final SignInService signInService;

    public SignInController(SignInService signInService) {
        this.signInService = signInService;
    }

    @PostMapping("/signin")
    public ResponseEntity<String> signIn(
            @RequestBody Map<String, String> request) {

        String username = request.get("username");
        String password = request.get("password");

        String result = signInService.signIn(username, password);

        if (result.equals("Login successful")) {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(result);
        }

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(result);
    }
}
