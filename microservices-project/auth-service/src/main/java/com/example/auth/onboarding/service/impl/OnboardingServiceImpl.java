package com.example.auth.onboarding.service.impl;

//import com.example.auth.onboarding.dto.JwtResponse;
//import com.example.auth.onboarding.dto.LoginRequest;
//import com.example.auth.onboarding.dto.LoginResponse;
//import com.example.auth.onboarding.dto.RegisterRequest;
//import com.example.auth.onboarding.dto.RegisterResponse;
//import com.example.auth.onboarding.dto.VerifyOtpRequest;
import com.example.auth.onboarding.dto.request.LoginRequest;
import com.example.auth.onboarding.dto.request.RegisterRequest;
import com.example.auth.onboarding.dto.request.VerifyOtpRequest;
import com.example.auth.onboarding.dto.response.JwtResponse;
import com.example.auth.onboarding.dto.response.LoginResponse;
import com.example.auth.onboarding.dto.response.RegisterResponse;
import com.example.auth.onboarding.entity.Otp;
import com.example.auth.onboarding.entity.User;
import com.example.auth.onboarding.mapper.UserMapper;
import com.example.auth.onboarding.repository.OtpRepository;
import com.example.auth.onboarding.repository.UserRepository;
import com.example.auth.onboarding.service.OnboardingService;
import com.example.auth.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class OnboardingServiceImpl implements OnboardingService {

    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;

    @Override
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.existsByMobileNo(request.getMobileNo())) {
            throw new RuntimeException("Mobile number already registered");
        }

        User user = userMapper.toEntity(request);

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                "User registered successfully"
        );
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByMobileNo(request.getMobileNo())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String otp = String.valueOf(
                100000 + new Random().nextInt(900000)
        );

        Otp otpEntity = otpRepository.findByMobileNo(request.getMobileNo())
                .orElse(new Otp());

        otpEntity.setMobileNo(request.getMobileNo());
        otpEntity.setOtp(otp);
        otpEntity.setVerifyFlag(false);

        otpRepository.save(otpEntity);

        return LoginResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .otp(otp)
                .build();
    }

    @Override
    public JwtResponse verifyOtp(VerifyOtpRequest request) {

        Otp otpRecord = otpRepository.findByMobileNo(request.getMobileNo())
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (!otpRecord.getOtp().equals(request.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        otpRecord.setVerifyFlag(true);
        otpRepository.save(otpRecord);

        String token = jwtUtil.generateToken(request.getMobileNo());

        return new JwtResponse(token);
    }
}