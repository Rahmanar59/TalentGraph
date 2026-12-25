package com.talentgraph.controller;

import com.talentgraph.model.Notification;
import com.talentgraph.repo.NotificationRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "http://localhost:5173")
public class NotificationController {

    private final NotificationRepository notifications;

    public NotificationController(NotificationRepository notifications) {
        this.notifications = notifications;
    }

    // Get all notifications for a user
    @GetMapping("/{userId}")
    public List<Notification> getNotifications(@PathVariable Long userId) {
        return notifications.findByUserIdOrderByCreatedAtDesc(userId);
    }

    // Get unread notifications
    @GetMapping("/{userId}/unread")
    public List<Notification> getUnread(@PathVariable Long userId) {
        return notifications.findByUserIdAndReadFalseOrderByCreatedAtDesc(userId);
    }

    // Mark notification as read
    @PutMapping("/{id}/read")
    public Optional<Notification> markRead(@PathVariable Long id) {
        return notifications.findById(id).map(notification -> {
            notification.setRead(true);
            return notifications.save(notification);
        });
    }
}