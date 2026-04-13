package com.training.studentmanagementsystem.service;

import com.training.studentmanagementsystem.component.NotificationComponent;
import org.springframework.stereotype.Service;

/**
 * NotificationService
 * Handles notification business logic
 * Triggering the notification based on events or actions.
 */
@Service
public class NotificationService {

    private final NotificationComponent notificationComponent;

    // Constructor injection
    public NotificationService(NotificationComponent notificationComponent) {
        this.notificationComponent = notificationComponent;
    }

    // Trigger a notification
    public String triggerNotification(String action) {
        if (action == null || action.trim().isEmpty()) {
            throw new RuntimeException("Action cannot be empty");
        }
        return notificationComponent.sendNotification("Action triggered: " + action);
    }
}