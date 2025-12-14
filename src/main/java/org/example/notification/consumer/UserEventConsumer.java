package org.example.notification.consumer;

import org.example.event.UserEvent;
import org.example.notification.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserEventConsumer {

    @Autowired
    private EmailService emailService;

    @KafkaListener(topics = "${kafka.topic.user-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void handleUserEvent(UserEvent event) {
        System.out.println("Получено событие из Kafka: " + event);

        if ("CREATED".equals(event.getOperation())) {
            emailService.sendUserCreatedEmail(event.getEmail());
        } else if ("DELETED".equals(event.getOperation())) {
            emailService.sendUserDeletedEmail(event.getEmail());
        } else {
            System.out.println("Неизвестная операция: " + event.getOperation());
        }
    }
}