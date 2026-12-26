package com.example.vendr.repositories;

import com.example.vendr.entities.OtpEntity;
import com.example.vendr.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpVerificationRepository extends JpaRepository<OtpEntity, Long> {
    Optional<OtpEntity> findTopByEmailOrderByCreatedAtDesc(String email);

    @Modifying
    @Query("delete from OtpEntity o where o.verified = false ")
    boolean deleteAllByVerifiedFalse(boolean verified);

  @Query("select u from UserEntity  u where u.isVerified = false  and u.email = :previousEmail")
    UserEntity findUnverifiedUserByEmail(String previousEmail);

}
