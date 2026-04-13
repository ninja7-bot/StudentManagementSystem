package com.training.studentmanagementsystem.controller;

import com.training.studentmanagementsystem.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * NotificationController
 * Handles notification API requests
 * Basically, notifications are triggered from here.
 */
@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    // Constructor injection
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * API 5: POST http://localhost:8080/notifications/trigger?action=StudentEnrolled
     *
     * @RequestParam gets the value from the URL after ?
     * defaultValue is used if no action is provided
     */
    @PostMapping("/trigger")
    public ResponseEntity<Map<String, String>> triggerNotification(
            @RequestParam(defaultValue = "General Event") String action) {

        String result = notificationService.triggerNotification(action);

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", result);
        response.put("action", action);

        return ResponseEntity.ok(response);
    }
}