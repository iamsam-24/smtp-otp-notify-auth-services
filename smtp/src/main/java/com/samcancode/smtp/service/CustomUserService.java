package com.samcancode.smtp.service;

import com.samcancode.smtp.entity.CustomUserDetail;
import com.samcancode.smtp.entity.User;
import com.samcancode.smtp.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserService implements UserDetailsService {

    private UserRepository userRepository;

    public CustomUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {
       User user=userRepository.findByEmail(email)
               .orElseThrow(()->
                       new RuntimeException("No email found "));
       //easyy one this time
       return new CustomUserDetail(user);
    }
}
