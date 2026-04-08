package com.workstudy.controller;

import com.workstudy.service.AuthService;
import com.workstudy.service.OtpService;
import com.workstudy.dto.LoginRequest;
import com.workstudy.dto.OtpRequest;
import com.workstudy.dto.RegisterRequest;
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
    public ResponseEntity<?> register(@RequestBody RegisterRequest body) {
        try {
            String role = body.getRole() != null ? body.getRole() : "student";
            return ResponseEntity.ok(authService.register(body.getName(), body.getEmail(), body.getPassword(), role));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest body) {
        try {
            authService.validateCredentials(body.getEmail(), body.getPassword());
            otpService.generateAndSendOtp(body.getEmail());
            return ResponseEntity.ok(Map.of("msg", "OTP sent to your email"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpRequest body) {
        try {
            boolean valid = otpService.verifyOtp(body.getEmail(), body.getOtp());
            if (!valid) {
                return ResponseEntity.badRequest().body(Map.of("msg", "Invalid or expired OTP"));
            }
            return ResponseEntity.ok(authService.login(body.getEmail(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }
}
