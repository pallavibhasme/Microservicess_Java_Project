package com.example.auth.onboarding.entity;
//package com.example.auth.onboarding.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "otp_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Otp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mobileNo;

    private String otp;

    private Boolean verifyFlag;
}
