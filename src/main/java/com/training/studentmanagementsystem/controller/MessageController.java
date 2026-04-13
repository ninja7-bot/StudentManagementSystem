package com.training.studentmanagementsystem.controller;

import com.training.studentmanagementsystem.service.MessageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * MessageController
 * Handles message formatting requests
 *
 * The controller just passes the type to the message service
 * The message service then decides which formatter to use
 */
@RestController
@RequestMapping("/message")
public class MessageController {

    private final MessageService messageService;

    // Constructor injection
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    /**
     * API 6: GET http://localhost:8080/message?type=SHORT&content=Hello
     * API 6: GET http://localhost:8080/message?type=LONG&content=Hello
     *
     * Controller just forwards the request to service
     */
    @GetMapping
    public ResponseEntity<Map<String, String>> getMessage(
            @RequestParam String type,
            @RequestParam(defaultValue = "Welcome to Student Management System") String content) {

        try {
            String formattedMessage = messageService.generateMessage(type, content);

            Map<String, String> response = new HashMap<>();
            response.put("type", type.toUpperCase());
            response.put("message", formattedMessage);
            response.put("status", "success");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", e.getMessage());

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }
}
