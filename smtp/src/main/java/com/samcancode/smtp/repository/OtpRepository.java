package com.samcancode.smtp.repository;


import com.samcancode.smtp.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OtpRepository extends JpaRepository<OtpVerification, UUID> {

}
