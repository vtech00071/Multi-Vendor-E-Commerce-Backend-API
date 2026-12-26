package com.example.vendr.mappers;

import com.example.vendr.dtos.response.UsersResponse;
import com.example.vendr.entities.UserEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;
@Component

public class UserDtoMapper implements Function<UserEntity, UsersResponse> {

    @Override
    public UsersResponse apply(UserEntity userEntity) {
        return new UsersResponse(
                userEntity.getId(),
                userEntity.getUsername(),
                userEntity.getEmail(),
                userEntity.getCreateAt(),
                userEntity.getRole()
        );
    }
}
