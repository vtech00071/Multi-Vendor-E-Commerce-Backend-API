package com.example.vendr.services;

import jakarta.mail.MessagingException;

public interface EmailService {

    void sendOtp(String recipient , String otpCode) throws MessagingException;
    void sendWelcomeEmailMessage(String recipient, String subject , String message) throws MessagingException;

    void sendHtmlOtp(String recipient, String otpCode);
}
