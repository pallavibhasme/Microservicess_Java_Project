package com.example.auth.onboarding.repository;

//package com.example.auth.onboarding.repository;

import com.example.auth.onboarding.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByMobileNo(String mobileNo);

    boolean existsByMobileNo(String mobileNo);

    boolean existsByEmail(String email);


}