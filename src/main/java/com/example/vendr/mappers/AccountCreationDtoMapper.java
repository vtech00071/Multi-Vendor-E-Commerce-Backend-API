package com.example.vendr.mappers;

import com.example.vendr.dtos.request.AccountRegistrationDto;
import com.example.vendr.entities.UserEntity;
import com.example.vendr.enums.Roles;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class AccountCreationDtoMapper implements Function<AccountRegistrationDto, UserEntity> {



    @Override
    public UserEntity apply(AccountRegistrationDto accountRegistrationDto) {

        UserEntity userEntityModel = new UserEntity();
        userEntityModel.setUsername(accountRegistrationDto.username());
        userEntityModel.setEmail(accountRegistrationDto.email());
        userEntityModel.setIsVerified(false);
        userEntityModel.setRole(Roles.valueOf(String.valueOf(accountRegistrationDto.role())));

        return userEntityModel;
    }
}
