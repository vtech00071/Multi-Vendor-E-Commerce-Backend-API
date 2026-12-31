package com.example.vendr.serviceImplement;

import com.example.vendr.Response.Response;
import com.example.vendr.Response.SuccessResponse;
import com.example.vendr.dtos.request.AccountRegistrationDto;
import com.example.vendr.dtos.request.LoginRequestDto;
import com.example.vendr.entities.CartEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.enums.Roles;
import com.example.vendr.exceptions.*;
import com.example.vendr.mappers.AccountCreationDtoMapper;
import com.example.vendr.repositories.CartRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.EmailService;
import com.example.vendr.services.OtpService;
import jakarta.mail.MessagingException;
import lombok.*;
import lombok.Data;
import com.example.vendr.services.UserAuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static com.example.vendr.enums.Roles.ADMIN;
import static com.example.vendr.enums.Roles.CUSTOMER;

@AllArgsConstructor
@Validated
@Data
@Service
public class UserAuthServiceImp implements UserAuthService {


    private final UserRepository userRepository;
    private final AccountCreationDtoMapper accountCreationDtoMapper;
    private final EmailService emailService;
    private final OtpService otpService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CartRepository cartRepository;


    @Override
    public Response registerUser(AccountRegistrationDto accountRegistrationDto) throws MessagingException {

        List<Roles> roles = new ArrayList<>();
        roles.add(ADMIN);
        roles.add(Roles.VENDOR);
        roles.add(Roles.CUSTOMER);

        if (!roles.contains(accountRegistrationDto.role())) {
            throw new InvalidRoleException("invalid Role try Vendor Customer or Admin");
        }

        if (accountRegistrationDto.password().length() < 6) {
            throw new InvalidPasswordRuntimeException("invalid password please try again");
        }
        if (accountRegistrationDto.role().equals(ADMIN)) {
            return verifyAdmin(accountRegistrationDto);
        }
        if (accountRegistrationDto.role().equals(CUSTOMER)) {
            return createCustomerAccount(accountRegistrationDto);

        }
        UserEntity userEntity = accountCreationDtoMapper.apply(accountRegistrationDto);
        userEntity.setPassword(passwordEncoder.encode(accountRegistrationDto.password()));
        otpService.generateAndSendOtp(userEntity.getEmail());
        userRepository.save(userEntity);

        return SuccessResponse
                .builder()
                .message("vendor account created successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();


    }


    public Response createCustomerAccount(AccountRegistrationDto accountRegistrationDto) throws MessagingException {

        UserEntity userEntity = accountCreationDtoMapper.apply(accountRegistrationDto);
        userEntity.setPassword(passwordEncoder.encode(accountRegistrationDto.password()));
        otpService.generateAndSendOtp(userEntity.getEmail());
        userRepository.save(userEntity);

        CartEntity cartEntity = CartEntity.builder()
                .userEntity(userEntity)
                .build();

        cartRepository.save(cartEntity);

        return SuccessResponse
                .builder()
                .message("customer account created successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }


    public Response verifyAdmin(AccountRegistrationDto accountRegistrationDto) throws MessagingException {
        List<UserEntity> userEntities = userRepository
                .findAll()
                .stream()
                .filter(f -> f.getRole().equals(ADMIN))
                .toList();

        if (userEntities.size() > 1) {
            throw new MaxAdminLimitExceededException("Maximum number of admins (1) has been reached");
        }
        UserEntity userEntity = accountCreationDtoMapper.apply(accountRegistrationDto);
        userEntity.setPassword(passwordEncoder.encode(accountRegistrationDto.password()));
        userRepository.save(userEntity);

        return SuccessResponse
                .builder()
                .message("ADMIN account created successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();

    }


    @Override
    public ResponseEntity<?> login(LoginRequestDto loginRequestDto) {
        String username = loginRequestDto.username();
        String password = loginRequestDto.password();
        Authentication authentication = authenticationManager

                .authenticate(new UsernamePasswordAuthenticationToken(username, password));

        if (authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.OK).body(jwtService.generateToken(username));
        }
        throw new InvalidCredentialsRuntimeException("invalid username or password");
    }

    @Override
    public String authenticateUser(LoginRequestDto user) {

        String username = user.username();
        String password = user.password();

        UserEntity userEntityModel = userRepository.findByUsernameAndDeletedFalse(username, false)
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("invalid username or password"));

        if (!passwordEncoder.matches(password, userEntityModel.getPassword())) {
            throw new InvalidCredentialsRuntimeException("invalid username or password");
        }

//        if (!userEntityModel.isVerified()) {
//            throw new UserNotVerifiedRuntimeException("User account is not verified. Please complete email verification before logging in.");
//        }
        return jwtService.generateToken(username);

    }


}
