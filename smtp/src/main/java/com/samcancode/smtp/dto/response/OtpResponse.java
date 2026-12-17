package com.samcancode.smtp.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class OtpResponse {


    private String message;
    private LocalDateTime expires_at;
}