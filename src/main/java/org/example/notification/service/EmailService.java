package org.example.notification.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendUserCreatedEmail(String toEmail) {
        String subject = "Добро пожаловать!";
        String text = "Здравствуйте! Ваш аккаунт на сайте был успешно создан.";
        sendEmail(toEmail, subject, text);
    }

    public void sendUserDeletedEmail(String toEmail) {
        String subject = "Ваш аккаунт удален";
        String text = "Здравствуйте! Ваш аккаунт был удалён.";
        sendEmail(toEmail, subject, text);

    }

    public void sendCustomEmail(String toEmail, String subject, String message) {
        sendEmail(toEmail, subject, message);
    }

    private void sendEmail(String toEmail, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject(subject);
            message.setText(text);
            message.setFrom("notification@userservice.com");

            mailSender.send(message);
            System.out.println("Email отправлен на: " + toEmail);
        } catch (Exception e) {
            System.err.println("Ошибка отправки email на " + toEmail + ": " + e.getMessage());
        }

    }
}

