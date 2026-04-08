package com.workstudy.controller;

import com.workstudy.service.AuthService;
import com.workstudy.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    private OtpService otpService;

    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        try {
            return ResponseEntity.ok(authService.register(
                body.get("name"), body.get("email"),
                body.get("password"), body.getOrDefault("role", "student")));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        try {
            authService.validateCredentials(body.get("email"), body.get("password"));
            otpService.generateAndSendOtp(body.get("email"));
            return ResponseEntity.ok(Map.of("msg", "OTP sent to your email"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> body) {
        try {
            String email = body.get("email");
            String otp = body.get("otp");
            if (!otpService.verifyOtp(email, otp)) {
                return ResponseEntity.badRequest().body(Map.of("msg", "Invalid or expired OTP"));
            }
            return ResponseEntity.ok(authService.login(email, null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }
}
