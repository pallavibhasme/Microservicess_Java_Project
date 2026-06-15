package com.example.auth.onboarding.dto.response;

//package com.example.auth.onboarding.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String otp;
}
