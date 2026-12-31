package com.example.vendr.controllers;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.*;
import com.example.vendr.serviceImplement.JwtService;
import com.example.vendr.services.OtpService;
import com.example.vendr.services.UserService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.Data;
import com.example.vendr.services.UserAuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Data
@RestController
@RequestMapping("/api/v1/auth")
public class UserAuthController {

    private final UserAuthService userAuthService;
    private final OtpService otpService;
    private final JwtService jwtService;
    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody AccountRegistrationDto accountRegistrationDto) throws MessagingException {
        return ResponseEntity.ok(userAuthService.registerUser(accountRegistrationDto));
    }
    
    @PostMapping("/sessions")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginRequestDto user) {
        return ResponseEntity.ok(userAuthService.authenticateUser(user));
    }


    @PostMapping("/sessions/dao")
    public ResponseEntity<?> loginUserByDaoAuth(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        userAuthService.login(loginRequestDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(jwtService.generateToken(loginRequestDto.username()));
    }


    @PostMapping("/password-resets")
    public ResponseEntity<?> verifyConfirmNewPassword(@RequestBody ForgetPasswordRequestDto forgetPasswordRequestDto) throws MessagingException {
        return ResponseEntity.ok(userService.forgotPassword(forgetPasswordRequestDto));

    }

    @PostMapping("/password-resets/verification")
    public ResponseEntity<?> verifyForgotPassword(@RequestBody ForgetPasswordVerifyDto forgetPasswordVerifyDto) throws MessagingException {
        return ResponseEntity.ok(userService.verifyForgotPassword(forgetPasswordVerifyDto));

    }


    @PostMapping("/otp-verifications")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpRequestDto otpRequestDto) {
        return ResponseEntity.ok(otpService.verifyOtp(otpRequestDto));
    }

    @PostMapping("/otp-deliveries")
    public ResponseEntity<?> resendOtp(@RequestBody EmailResend emailResend) throws MessagingException {
        return otpService
                .generateAndSendOtp(emailResend.email());
    }

    @PatchMapping("/otp-email")
    public ResponseEntity<?> editOtpEmail(@RequestBody EditOtpEmailDto editOtpEmailDto) throws MessagingException {
        return otpService.editOtpEmail(editOtpEmailDto.previousEmail(), editOtpEmailDto.newEmail());
    }

}
