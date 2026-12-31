package com.example.vendr.serviceImplement;


import com.example.vendr.Response.Response;
import com.example.vendr.Response.SuccessResponse;
import com.example.vendr.dtos.request.*;
import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.dtos.response.VendorResponseDto;
import com.example.vendr.entities.LocationEntity;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.enums.Roles;
import com.example.vendr.exceptions.*;
import com.example.vendr.mappers.ProductDtoMapper;
import com.example.vendr.mappers.UserDtoMapper;
import com.example.vendr.mappers.VendorResponseDtoMapper;
import com.example.vendr.repositories.LocationRepository;
import com.example.vendr.repositories.OtpVerificationRepository;
import com.example.vendr.repositories.UserRepository;
import com.example.vendr.services.OtpService;
import com.example.vendr.services.UserService;
import com.example.vendr.utility.DistanceCalculator;
import jakarta.mail.MessagingException;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.example.vendr.enums.Roles.VENDOR;

@Data
@AllArgsConstructor


@Service
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;
    private final UserDtoMapper userDtoMapper;
    private final OtpService otpService;
    private final OtpVerificationRepository otpVerificationRepository;
    private final PasswordEncoder passwordEncoder;
    private final ProductDtoMapper productDtoMapper;
    private final LocationRepository locationRepository;
    private final VendorResponseDtoMapper vendorResponseDtoMapper;

    private static final double EARTH_RADIUS = 6371;


//
//    @Override
//    public List<UsersResponse> getAllUsers() {
//        return userRepository
//                .findAllVerifiedNonDeletedUsers()
//                .stream()
//                .map(userDtoMapper)
//                .toList();
//    }


    @Override
    public List<VendorResponseDto> getNearbyVendor(UserDetails userDetails, RangeRequestDto rangeRequestDto) {

        double start = rangeRequestDto.startKm();
        double stop = rangeRequestDto.stopKm();


        UserEntity userEntity = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("this username does not exist"));


        List<UserEntity> vendors = userRepository.findAll()
                .stream()
                .filter(vendor -> vendor.getRole().equals(VENDOR))
                .toList();

        List<UserEntity> nearbyVendors = new ArrayList<>();

        for (UserEntity vendor : vendors) {

            double distance = DistanceCalculator.calculateDistance(
                    vendor.getLatitude(),
                    vendor.getLongitude(),
                    userEntity.getLatitude(),
                    userEntity.getLongitude()
            );

            if (distance >= start && distance <= stop) {
                nearbyVendors.add(vendor);
            }
        }

        if (nearbyVendors.isEmpty()) {
            throw new NoVendorNearByRuntimeException(
                    "Unfortunately, we don't have any vendors nearby"
            );
        }

        return nearbyVendors.stream()
                .map(vendorResponseDtoMapper)
                .toList();

    }


    @Override
    public Response saveUserLocation(UserLocationRequestDto locationRequestDto, UserDetails userDetails) {
        UserEntity userEntity = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("this username does not exist please try again"));

        if (userEntity.getLocationEntity() != null) {
            throw new UserLocationAlreadyExistsException("you already have a location; update it instead");
        } else {
//            this will set the success response
            SuccessResponse successResponse = new SuccessResponse();
            successResponse.setStatusCode(HttpStatus.OK);
            successResponse.setTimeStamp(LocalDateTime.now());


//            this will save the location entity
            LocationEntity locationEntity = new LocationEntity();
            locationEntity.setLatitude(locationRequestDto.latitude());
            locationEntity.setLongitude(locationRequestDto.longitude());
            locationEntity.setUserEntity(userEntity);
            locationRepository.save(locationEntity);
            userEntity.setLocationEntity(locationEntity);

            userRepository.save(userEntity);

            if (userEntity.getRole().equals(Roles.VENDOR)) {
                successResponse.setMessage("vendor location saved successfully");
                return successResponse;
            } else if (userEntity.getRole().equals(Roles.CUSTOMER)) {
                successResponse.setMessage("customer location saved successfully");
                return successResponse;

            }
            throw new RuntimeException("this role is not identified");

        }

    }

    @Override
    public Response updateUserLocation(UserLocationRequestDto locationRequestDto, UserDetails userDetails) {
        UserEntity userEntity = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("this username does not exist please try again"));

        userEntity.setLatitude(locationRequestDto.latitude());
        userEntity.setLongitude(locationRequestDto.longitude());

        SuccessResponse successResponse = new SuccessResponse();
        successResponse.setStatusCode(HttpStatus.OK);
        successResponse.setTimeStamp(LocalDateTime.now());


        userRepository.save(userEntity);

        if (userEntity.getRole().equals(VENDOR)) {
            successResponse.setMessage("vendor location saved successfully");
            return successResponse;
        } else if (userEntity.getRole().equals(Roles.CUSTOMER)) {
            successResponse.setMessage("customer location saved successfully");
            return successResponse;

        }
        throw new RuntimeException("this role is not identified");
    }


    @Override
    public UsersResponse getUserById(Long id) {
        UserEntity userEntity = userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("this users does not exist please try another id"));
        return UsersResponse
                .builder()
                .username(userEntity.getUsername())
                .id(userEntity.getId())
                .email(userEntity.getEmail())
                .roles(userEntity.getRole())
                .createdAt(userEntity.getCreateAt())
                .build();
    }


    @Override
    public Response updateEmail(Long id, AccountRegistrationDto newEmail) {

        String email = newEmail.email();
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("this users does not exist please try another id"));

        userEntity.setEmail(email);
        userRepository.save(userEntity);

        return SuccessResponse.builder()
                .message("email updated successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();
    }


    @Override
    public Response updatePassword(Long id, PasswordUpdateDto newPassword) {

        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("this user does not exist"));

        String password = newPassword.password();
        if (password == null || password.isBlank()) {
            throw new BlankRole("empty fields please try again");
        }
        if (password.length() < 6) {
            throw new InvalidPasswordRuntimeException("invalid password please try again");
        }

        userEntity.setPassword(password);
        userRepository.save(userEntity);

        return SuccessResponse.builder()
                .message("password updated successfully")
                .statusCode(HttpStatus.OK)
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @Override
    public Response updateUsername(Long id, AccountRegistrationDto newUsername) {

        //first check if the user exists in the database by the id
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("this user does not exist"));

        // now we will do the proper authentication and the bussiness logic
        String username = newUsername.username();

        if (username == null || username.isBlank()) {
            throw new BlankFieldException("blank field please try again");
        }
        if (userRepository.findByUsername(username).isPresent()) {
            //how do they do that feature that helps suggests user
            throw new UserNameAlreadyExists(username + " already owned by a user try another one");
        }

        userEntity.setUsername(username);
        userRepository.save(userEntity);

        return SuccessResponse
                .builder()
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.OK)
                .message("username updated successfully")
                .build();
    }

    @Override
    public Response updateProfile(Long id, Map<String, Object> newUserUpdate) {

        UserEntity existingUserEntity = userRepository.findById(id)
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("user does not exist please try again"));
        newUserUpdate.forEach((key, value) -> {

            Field field = ReflectionUtils.findField(UserEntity.class, key);

            if (field != null) {
                field.setAccessible(true);

                ReflectionUtils.setField(field, existingUserEntity, value);
            }

        });
        userRepository.save(existingUserEntity);

        return SuccessResponse
                .builder()
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.OK)
                .message("username updated successfully")
                .build();
    }

    @Override
    public Response deleteUser(Long id) {
        //find the entity
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new InvalidCredentialsRuntimeException("this user does not exist please try again"));

        //change the deleted state of the entity
        userEntity.setDeleted(true);
        //then save the entity back into the database after updating it
        userRepository.save(userEntity);

        // i will still have to add that implementation to make sure that it deletes after 30 days
        return SuccessResponse
                .builder()
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.OK)
                .message("Account deleted successfully. Your account will be permanently deleted after 30 days.")
                .build();

    }

    @Override
    public Response forgotPassword(ForgetPasswordRequestDto forgetPasswordRequestDto) throws MessagingException {
        UserEntity userEntity = userRepository.findByUsernameOrEmail(forgetPasswordRequestDto.usernameOrEmail());
        if (userEntity == null) {
            throw new UsernameNotFoundException("invalid username or email");
        }
        otpService.generateAndSendOtp(userEntity.getEmail());
        return SuccessResponse
                .builder()
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.OK)
                .message("a code have been sent to your email verify")
                .build();
    }


    @Override
    public Response verifyForgotPassword(ForgetPasswordVerifyDto forgetPasswordVerifyDto) throws MessagingException {

        UserEntity userEntity = userRepository.findByUsernameOrEmail(forgetPasswordVerifyDto.email());
        if (userEntity == null) {
            throw new UsernameNotFoundException("invalid username or email");
        }

        String email = forgetPasswordVerifyDto.email();
        String otp = forgetPasswordVerifyDto.otp();
        String newPassword = forgetPasswordVerifyDto.newPassword();

        OtpRequestDto forgetPasswordOtp = new OtpRequestDto(email, otp);
        if (otpService.verifyOtp(forgetPasswordOtp).getMessage().equals("success")) {
            PasswordUpdateDto passwordUpdateDto = new PasswordUpdateDto(newPassword);
            return updatePassword(userEntity.getId(), passwordUpdateDto);

        } else {
            return otpService.verifyOtp(forgetPasswordOtp);
        }


    }


}
