package com.example.auth.onboarding.controller;

import com.example.auth.onboarding.dto.request.RegisterRequest;
import com.example.auth.onboarding.dto.request.LoginRequest;
import com.example.auth.onboarding.dto.request.VerifyOtpRequest;

import com.example.auth.onboarding.dto.response.RegisterResponse;
import com.example.auth.onboarding.dto.response.LoginResponse;
import com.example.auth.onboarding.dto.response.JwtResponse;

import com.example.auth.onboarding.service.OnboardingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/onboarding")
@RequiredArgsConstructor
public class OnboardingController {

    private final OnboardingService onboardingService;

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {
        return onboardingService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return onboardingService.login(request);
    }

    @PostMapping("/verify-otp")
    public JwtResponse verifyOtp(@RequestBody VerifyOtpRequest request) {
        return onboardingService.verifyOtp(request);
    }
}