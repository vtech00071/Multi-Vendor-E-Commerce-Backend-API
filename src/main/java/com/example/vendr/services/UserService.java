package com.example.vendr.services;

import com.example.vendr.Response.Response;
import com.example.vendr.dtos.request.*;
import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.dtos.response.VendorResponseDto;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;
import java.util.Map;

public interface UserService {
//    List<UsersResponse> getAllUsers();

    //we can make the distance a request parameter
    List<VendorResponseDto> getNearbyVendor(UserDetails userDetails, RangeRequestDto rangeRequestDto);

    Response saveUserLocation(@Valid  UserLocationRequestDto locationRequestDto, UserDetails userDetails);

    Response updateUserLocation(UserLocationRequestDto locationRequestDto, UserDetails userDetails);

    UsersResponse getUserById(Long id);
    //this is a function to update the user
    Response updateEmail(Long id, AccountRegistrationDto newEmail);
    // this method is to update the password
    Response updatePassword(Long id, PasswordUpdateDto newPassword);
    Response updateUsername(Long id, AccountRegistrationDto newUsername);
    Response updateProfile(Long id, Map<String, Object> newUserUpdate);
    Response deleteUser(Long id);

    Response forgotPassword(ForgetPasswordRequestDto forgetPasswordRequestDto) throws MessagingException;

    Response verifyForgotPassword(ForgetPasswordVerifyDto forgetPasswordVerifyDto) throws MessagingException;

//    Response verifyForgotPassword(OtpRequestDto otpRequestDto) throws MessagingException;
}
