package com.TopGun.notification_service.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final List<String> notifications = new ArrayList<>();

    // 📩 Listen to Kafka
    @KafkaListener(topics = "transaction-events", groupId = "notification-group")
    public void listenTransactionEvents(String message) {
        notifications.add(message);
        System.out.println("📢 New Notification: " + message);
    }

    // 🔍 Get all notifications
    @GetMapping
    public List<String> getNotifications() {
        return notifications;
    }
}
