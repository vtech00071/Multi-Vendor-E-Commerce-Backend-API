package com.example.vendr.repositories;

import com.example.vendr.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @Query("select u from UserEntity u where  u.username = :username and  u.deleted = false ")
    Optional<UserEntity> findByUsernameAndDeletedFalse(String username, boolean deleted);


    @Query("select u from UserEntity u where u.deleted = false ")
    List<UserEntity> femiQueryToRetrieveNonDeletedUsers();

    @Query("select u from UserEntity u where u.deleted = false  and u.isVerified = true ")
    List<UserEntity> findAllVerifiedNonDeletedUsers();

    Optional<UserEntity> findByIdAndDeletedFalse(Long id);

    Optional<UserEntity> findByUsername(String username);

    UserEntity findByEmail(String email);

    @Query("SELECT u FROM UserEntity u WHERE u.username = :usernameOrEmail OR u.email = :usernameOrEmail")
    UserEntity findByUsernameOrEmail(String usernameOrEmail);

    UserEntity findByEmailAndDeletedFalse(String email, boolean deleted);
}
