package com.example.vendr.configuration;

import com.example.vendr.Response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private static final ObjectMapper MAPPER = new ObjectMapper().registerModule(new JavaTimeModule());
    private static final String INVALID_TOKEN = "INVALID_TOKEN";
    private static final String TOKEN_EXPIRED = "TOKEN_EXPIRED";
    private static final String JWT_ERROR_ATTRIBUTE = "jwt_error";

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {

        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        String responseDetails;

        Object jtwError = request.getAttribute(JWT_ERROR_ATTRIBUTE);

        if (TOKEN_EXPIRED.equals(jtwError)) {
            responseDetails = "this token have expired";
        } else if (INVALID_TOKEN.equals(jtwError)) {
            responseDetails = "access denied invalid token";

        } else {
            responseDetails = "Authentication required. Please provide a valid token.";
        }

        Response invalidAccess = Response.builder()
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .message(responseDetails)
                .build();


        MAPPER.writeValue(response.getOutputStream(), invalidAccess);


    }
}
