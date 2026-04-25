package com.evseminar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String FROM_EMAIL;

    // Send 6-digit verification code
    public void sendVerificationEmail(String toEmail, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_EMAIL);
        message.setTo(toEmail);
        message.setSubject("Email Verification - EV Seminar Registration");
        message.setText("Your verification code is: " + code +
                "\nPlease enter this code to complete your registration.");
        mailSender.send(message);
    }

    // Send welcome email after successful registration
    public void sendWelcomeEmail(String toEmail, String firstName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_EMAIL);
        message.setTo(toEmail);
        message.setSubject("Welcome to EV Seminar Registration System");
        message.setText("Dear " + firstName + ",\n\n" +
                "Welcome! Your account has been successfully created.\n" +
                "You can now log in and register for our upcoming EV seminars.\n\n" +
                "Best regards,\nEV Seminar Team");
        mailSender.send(message);
    }

    // Send seminar registration confirmation
    public void sendRegistrationEmail(String toEmail, String firstName,
                                       String modelNumber, String status) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_EMAIL);
        message.setTo(toEmail);
        message.setSubject("Seminar Registration - " + status);
        message.setText("Dear " + firstName + ",\n\n" +
                "Your registration for the " + modelNumber + " seminar has been processed.\n" +
                "Status: " + status + "\n\n" +
                ("Wait".equals(status) ?
                        "You are currently on the waitlist. We will notify you if a seat becomes available.\n" :
                        "Your seat has been confirmed. See you at the seminar!\n") +
                "\nBest regards,\nEV Seminar Team");
        mailSender.send(message);
    }

    // Send cancellation confirmation
    public void sendCancellationEmail(String toEmail, String firstName, String modelNumber) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_EMAIL);
        message.setTo(toEmail);
        message.setSubject("Seminar Registration Cancelled");
        message.setText("Dear " + firstName + ",\n\n" +
                "Your registration for the " + modelNumber + " seminar has been cancelled.\n\n" +
                "Best regards,\nEV Seminar Team");
        mailSender.send(message);
    }

    // Send waitlist promotion notification
    public void sendPromotionEmail(String toEmail, String firstName, String modelNumber) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_EMAIL);
        message.setTo(toEmail);
        message.setSubject("Good News - Your Seminar Registration is Confirmed!");
        message.setText("Dear " + firstName + ",\n\n" +
                "A seat has become available for the " + modelNumber + " seminar.\n" +
                "Your registration status has been updated from 'Wait' to 'Success'.\n\n" +
                "See you at the seminar!\n\n" +
                "Best regards,\nEV Seminar Team");
        mailSender.send(message);
    }
}
