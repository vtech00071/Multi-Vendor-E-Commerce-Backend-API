package com.example.vendr;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyownMail {
    private String sender;
    private String receiver;
    private String subject;
    private LocalDateTime time;
    private String message;

}
