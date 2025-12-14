package org.example.notification.controller;

import org.example.notification.dto.EmailRequest;
import org.example.notification.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    @Autowired
    private EmailService emailService;

    @PostMapping("/email")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request) {
        try {
            emailService.sendCustomEmail(
                    request.getToEmail(),
                    request.getSubject(),
                    request.getMessage()
            );
            return ResponseEntity.ok("Email отправлен успешно");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Ошибка отправки email: " + e.getMessage());
        }
    }
    @PostMapping("/user-created")
    public ResponseEntity<String> notifyUserCreated(@RequestParam String email) {
        emailService.sendUserCreatedEmail(email);
        return ResponseEntity.ok("Уведомление о создании отправлено");
    }

    @PostMapping("/user-deleted")
    public ResponseEntity<String> notifyUserDeleted(@RequestParam String email) {
        emailService.sendUserDeletedEmail(email);
        return ResponseEntity.ok("Уведомление об удалении отправлено");
    }


}
