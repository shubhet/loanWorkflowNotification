package com.example.loan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendWelcomeMail(String to, String name) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Loan Application Received");
        message.setText("Hi " + name + ",\n\n"
                + "Your loan application has been received successfully.\n"
                + "Our team will review it shortly.\n\n"
                + "Thank you!");

        mailSender.send(message);
    }
}