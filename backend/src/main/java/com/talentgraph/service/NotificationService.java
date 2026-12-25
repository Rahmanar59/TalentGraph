package com.talentgraph.service;

import com.talentgraph.model.Notification;
import com.talentgraph.repo.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationRepository notifications;

    public NotificationService(NotificationRepository notifications) {
        this.notifications = notifications;
    }

    public void send(Long userId, String title, String message, String type) {
        Notification notification = new Notification();

        notification.setUserId(userId);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);

        notifications.save(notification);
    }
}