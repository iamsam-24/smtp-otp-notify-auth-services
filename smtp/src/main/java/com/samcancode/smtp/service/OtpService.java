package com.samcancode.smtp.service;

import com.samcancode.smtp.dto.request.OtpRequest;
import com.samcancode.smtp.dto.response.OtpResponse;
import com.samcancode.smtp.entity.OtpVerification;
import com.samcancode.smtp.entity.User;
import com.samcancode.smtp.repository.OtpRepository;
import com.samcancode.smtp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OtpService {

    private OtpRepository otpRepository;
    private UserRepository userRepository;

    public OtpService(OtpRepository otpRepository, UserRepository userRepository) {
        this.otpRepository = otpRepository;
        this.userRepository = userRepository;
    }

    public OtpResponse generateOtp(UUID userId, OtpRequest request,UUID id){
        User user= userRepository.findById(userId).
                orElseThrow(()->
                        new RuntimeException("No user found"));


    }
}
