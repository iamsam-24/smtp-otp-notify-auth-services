package com.samcancode.smtp.dto.response;

import com.samcancode.smtp.entity.User;
import com.samcancode.smtp.entity.VerificationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class UserResponse {


    private UUID id;
    private String email;

    private LocalDateTime created_at;
    private VerificationStatus status;

    public static UserResponse from(User user){
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getCreated_at(),
                user.getEmailVerificationStatus()
        );
    }

}
