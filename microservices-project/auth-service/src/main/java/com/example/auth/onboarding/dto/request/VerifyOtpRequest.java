package com.example.auth.onboarding.dto.request;

//package com.example.auth.onboarding.dto;

import lombok.Data;

@Data
public class VerifyOtpRequest {

    private String mobileNo;
    private String otp;
}
