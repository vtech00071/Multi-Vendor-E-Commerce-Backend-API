package com.example.vendr.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public  class Response {
    private Object message;
    private HttpStatus statusCode;
    private LocalDateTime timeStamp;



}
