package com.TopGun.notification_service.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {

    @KafkaListener(topics = "transaction-events", groupId = "notification-group")
    public void handleTransactionEvent(String message) {
        System.out.println("🔔 Notification Received: " + message);

        // Here we could send an email/SMS (later enhancement)
    }
}
