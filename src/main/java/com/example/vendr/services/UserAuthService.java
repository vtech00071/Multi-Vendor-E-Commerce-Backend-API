package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.AccountRegistrationDto;
import com.example.vendr.dtos.request.LoginRequestDto;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

//this service will take care of anything that has to do with security and user authentication
public interface UserAuthService {
    ResponseEntity<Response> registerUser(@Valid AccountRegistrationDto accountRegistrationDto) throws MessagingException;

    String authenticateUser(@Valid LoginRequestDto user);

    ResponseEntity<?> login(LoginRequestDto loginRequestDto);

}
