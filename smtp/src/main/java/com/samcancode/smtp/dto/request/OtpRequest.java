package com.samcancode.smtp.dto.request;

import com.samcancode.smtp.entity.VerificationStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class OtpRequest {

    private UUID userId;

    private String otp;


}
