package com.example.auth.onboarding.dto.response;

//package com.example.auth.onboarding.dto;

import lombok.*;

@Data
@AllArgsConstructor
public class RegisterResponse {

    private Long userId;
    private String message;
}