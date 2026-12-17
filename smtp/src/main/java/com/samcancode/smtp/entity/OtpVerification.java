package com.samcancode.smtp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "otp_verification")
public class OtpVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinTable(name = "userId")
    private User user;

    private String hash_otp;
    private Long attempts;
     private LocalDateTime created_at;
     private LocalDateTime verified_at;
     private LocalDateTime expires_at;
}
