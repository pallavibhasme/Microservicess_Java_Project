package com.example.auth.onboarding.mapper;

//package com.example.auth.onboarding.mapper;

//import com.example.auth.onboarding.dto.RegisterRequest;
import com.example.auth.onboarding.dto.request.RegisterRequest;
import com.example.auth.onboarding.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(RegisterRequest request) {

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setMobileNo(request.getMobileNo());

        return user;
    }
}