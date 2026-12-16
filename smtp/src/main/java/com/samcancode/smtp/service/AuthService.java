package com.samcancode.smtp.service;

import com.samcancode.smtp.dto.request.UserRequest;
import com.samcancode.smtp.dto.response.UserResponse;
import com.samcancode.smtp.entity.User;
import com.samcancode.smtp.entity.VerificationStatus;
import com.samcancode.smtp.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private PasswordEncoder passwordEncoder;
    private UserRepository userRepository;

    public AuthService(PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    public UserResponse register(UserRequest userRequest){
        User user= new User() ;

        user.setEmail(userRequest.getEmail());

        String encodePass= passwordEncoder.encode(userRequest.getPassword());
        user.setPassword(encodePass);

        user.setCreated_at(LocalDateTime.now());
        user.setEmailVerificationStatus(VerificationStatus.UNVERIFIED);

        userRepository.save(user);
        return UserResponse.from(user);
    }
}
