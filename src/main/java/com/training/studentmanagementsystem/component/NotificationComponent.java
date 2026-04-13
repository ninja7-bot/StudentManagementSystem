package com.training.studentmanagementsystem.component;

import org.springframework.stereotype.Component;

/**
 * NotificationComponent
 * A reusable helper class for sending notifications
 * Responsible for sending messages or notifications.
 */
@Component
public class NotificationComponent {

    // Send a notification message
    public String sendNotification(String message) {
        // If implemented in a real app this would send email/SMS
        // For now this just prints and returns the message
        System.out.println("NOTIFICATION SENT: " + message);
        return "Notification sent successfully: " + message;
    }

    // Send notification when student is created
    public String notifyStudentCreated(String studentName, String course) {
        String message = "New student enrolled - Name: " + studentName + ", Course: " + course;
        return sendNotification(message);
    }

    // Send notification when student is deleted
    public String notifyStudentDeleted(Long studentId) {
        String message = "Student removed - ID: " + studentId;
        return sendNotification(message);
    }
}