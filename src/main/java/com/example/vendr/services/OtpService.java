package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.OtpRequestDto;
import jakarta.mail.MessagingException;
import org.springframework.http.ResponseEntity;

public interface OtpService {
    ResponseEntity<Response> generateAndSendOtp(String email) throws MessagingException;
    Response verifyOtp(OtpRequestDto otpRequestDto);
    ResponseEntity<?> editOtpEmail(String previousEmail , String newEmail);
}
