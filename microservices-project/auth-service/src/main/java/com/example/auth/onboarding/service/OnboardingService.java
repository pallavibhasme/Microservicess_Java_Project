package com.example.auth.onboarding.service;

//package com.example.auth.onboarding.service;

//import com.example.auth.onboarding.dto.*;
import com.example.auth.onboarding.dto.request.LoginRequest;
import com.example.auth.onboarding.dto.request.RegisterRequest;
import com.example.auth.onboarding.dto.request.VerifyOtpRequest;
import com.example.auth.onboarding.dto.response.JwtResponse;
import com.example.auth.onboarding.dto.response.LoginResponse;
import com.example.auth.onboarding.dto.response.RegisterResponse;

public interface OnboardingService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    JwtResponse verifyOtp(VerifyOtpRequest request);
}
