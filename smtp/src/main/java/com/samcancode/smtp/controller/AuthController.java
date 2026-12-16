package com.samcancode.smtp.controller;


import com.samcancode.smtp.dto.request.LoginRequest;
import com.samcancode.smtp.dto.response.LoginResponse;
import com.samcancode.smtp.service.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class AuthController {


    public JwtService jwtService;
    public AuthenticationManager authenticationManager;

    public AuthController(JwtService jwtService, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
        public LoginResponse login(@RequestBody LoginRequest request){

        Authentication authenticationRequest=UsernamePasswordAuthenticationToken.unauthenticated(
                request.getEmail(),
                request.getPassword()
        );
        Authentication authentication=authenticationManager.authenticate(authenticationRequest);

        String token =jwtService.generateToken(authentication);
        return new LoginResponse(token);
        }

}
