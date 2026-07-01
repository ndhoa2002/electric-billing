package com.example.electric_billing.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(String to, int kwh, long totalPrice){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Electricity Bill Notification");

        message.setText(
            "Electricity usage:\n" + 
            "kwh: " + kwh + "\n" +
            "Total: " + totalPrice + " VND"
        );
        mailSender.send(message);

    }

    @Async
    public void sendEmailAsync(String to, int kwh, long totalPrice){
        sendEmail(to, kwh, totalPrice);
    }
}
