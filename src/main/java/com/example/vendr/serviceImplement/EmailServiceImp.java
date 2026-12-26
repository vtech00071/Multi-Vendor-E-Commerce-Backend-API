package com.example.vendr.serviceImplement;

import com.example.vendr.services.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Date;


@Service
public class EmailServiceImp implements EmailService {

    private final JavaMailSender javaMailSender;
//    private final String senderEmail;

    public EmailServiceImp(JavaMailSender javaMailSender, @Value("${spring.mail.username}") String senderEmail) {
        this.javaMailSender = javaMailSender;
//        this.senderEmail = senderEmail;

    }

    public String loadTemplate() throws IOException {
        ClassPathResource template = new ClassPathResource("templates/index.html");
        return template.getContentAsString(StandardCharsets.UTF_8);
    }

    //this is a method to send otp
    @Override
    public void sendOtp(String email, String otpCode) throws MessagingException {
        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setTo(email);
        mailMessage.setSubject("OTP-VERIFICATION CODE");
        mailMessage.setText("Hello your otp code is " + otpCode + " you have few minutes before it expires ");

        javaMailSender.send(mailMessage);
    }

    //this is a method to send a normal otp to the client as a message
    @Override
    public void sendWelcomeEmailMessage(String recipient, String subject, String message) throws MessagingException {
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();

        simpleMailMessage.setTo(recipient);
        simpleMailMessage.setSubject(subject);
        simpleMailMessage.setText(message);

        javaMailSender.send(simpleMailMessage);


    }

    @Override
    public void sendHtmlOtp(String recipient, String otpCode) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, "UTF-8");

            String htmlText = loadTemplate();
            String senderEmail = "victorfemi91456@gmail.com";

            htmlText = htmlText.replace("{{OTP_CODE}}", otpCode);

            messageHelper.setFrom(senderEmail, "Vendr");
            messageHelper.setTo(recipient);
            messageHelper.setSubject("Verify Your Email Address");
            messageHelper.setText(htmlText, true);
            messageHelper.setSentDate(new Date());

            javaMailSender.send(mimeMessage);

        } catch (MessagingException | IOException e) {
            throw new RuntimeException(e);
        }

    }


}
