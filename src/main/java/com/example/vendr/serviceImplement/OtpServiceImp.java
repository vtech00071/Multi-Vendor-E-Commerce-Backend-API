package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.Response.SuccessResponse;
import com.example.vendr.dtos.request.OtpRequestDto;
import com.example.vendr.entities.OtpEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.exceptions.ExpiredOtpRuntimeException;
import com.example.vendr.exceptions.InvalidEmailRuntimeExceptions;
import com.example.vendr.exceptions.UsedOtpRuntimeException;
import com.example.vendr.repositories.OtpVerificationRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.EmailService;
import com.example.vendr.services.OtpService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.IllegalFormatCodePointException;

@RequiredArgsConstructor

@Component
public class OtpServiceImp implements OtpService {


    private final EmailService emailService;
    private final SecureRandom secureRandom = new SecureRandom();
    private final OtpVerificationRepository otpVerificationRepository;
    private final UserEntity userEntity;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    static Response successResponse = SuccessResponse
            .builder()
            .message("success")
            .statusCode(HttpStatus.OK)
            .timeStamp(LocalDateTime.now())
            .build();

    //this is the method that will generate and send otp and i will call this method when the user registers the account

    @Override
    public ResponseEntity<Response> generateAndSendOtp(String email) throws MessagingException {
        String generatedOtpCode = String.format(
                "%06d",
                secureRandom.nextInt(1_000_000)
        );

        OtpEntity otpEntity = OtpEntity
                .builder()
                .email(email)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .otpCode(passwordEncoder.encode(generatedOtpCode))
                .build();

        OtpEntity otpEntity1 = new OtpEntity();
        otpEntity1.setVerified(false);
        //here we are going to save the generatedOtpCode into the database
        otpVerificationRepository.save(otpEntity);

        emailService.sendHtmlOtp(email, generatedOtpCode);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(successResponse);
    }


    @Override
    public Response verifyOtp(OtpRequestDto otpRequestDto) {
        String email = otpRequestDto.email();
        String otp = otpRequestDto.otp();

        OtpEntity otpEntity = otpVerificationRepository.findTopByEmailOrderByCreatedAtDesc(email)
                .orElseThrow(() -> new RuntimeException("otp does not exist"));
        UserEntity userEntity = userRepository.findByEmail(email);
        if (userEntity == null) {
            throw new InvalidEmailRuntimeExceptions("invalid email please try again");
        }

        if (otpEntity.getVerified()) {
            throw new UsedOtpRuntimeException("this token has been used");
        }
        if (userEntity.getIsVerified()) {
            throw new UsedOtpRuntimeException("this account have been verified");
        }
        if (LocalDateTime.now().isAfter(otpEntity.getExpiryTime())) {
            throw new ExpiredOtpRuntimeException("this code have expire please try again");
        }
        if (!passwordEncoder.matches(otp, otpEntity.getOtpCode())) {
            throw new RuntimeException("Invalid otp please try again later");
        }
        otpEntity.setVerified(true);
        userEntity.setIsVerified(true);
        otpVerificationRepository.save(otpEntity);
        userRepository.save(userEntity);

        return Response.builder()
                .timeStamp(LocalDateTime.now())
                .message("success")
                .build();
    }

    @Override
    public ResponseEntity<?> editOtpEmail(String previousEmail, String newEmail) {

        UserEntity user = otpVerificationRepository.findUnverifiedUserByEmail(previousEmail);
        if (user == null) {
            throw new UsernameNotFoundException("user not found");
        }
        user.setEmail(newEmail);
        userRepository.save(user);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(successResponse);
    }


}
