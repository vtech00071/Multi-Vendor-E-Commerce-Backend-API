package com.example.vendr.serviceImplement;

import com.example.vendr.exceptions.ExpiredSessionException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service

public class JwtService {
    private final SecretKey secretKey;


    public JwtService(@Value("${jwt.secret}") String jwtSecret) {
        //we will first decode the key
        byte[] keyBytes = Base64.getDecoder().decode(jwtSecret.getBytes());
        //then we will convert it into a secret key that is usabale
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);

    }

    public String generateToken(String subject) {

        Map<String, String> claims = new HashMap<>();
        long currentTime = System.currentTimeMillis() + + 1000L * 60 * 60 * 24;
        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(subject)
                .issuedAt(new Date())
                .expiration(new Date(currentTime))
                .and()
                .signWith(secretKey)
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaims(token, Claims::getSubject);
    }

    public Date extractExpiry(String token) {
        return extractClaims(token, Claims::getExpiration);
    }

    private <T> T extractClaims(String token, Function<Claims, T> claimResolver) {
        Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private boolean expiry(String token) {
        if (!extractExpiry(token).before(new Date())) {
            return true;
        }
        throw new ExpiredSessionException("Session expired. Please log in again.");
    }

    public boolean validate(UserDetails userDetails, String token) {
        String username = extractUsername(token);
        boolean expiration = expiry(token);
        return (userDetails.getUsername().equals(username) && expiration);
    }
}
