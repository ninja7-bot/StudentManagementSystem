package com.training.studentmanagementsystem.service;

import com.training.studentmanagementsystem.component.LongMessageFormatter;
import com.training.studentmanagementsystem.component.ShortMessageFormatter;
import org.springframework.stereotype.Service;

/**
 * MessageService
 * Decides which formatter to use based on type
 * Basically, the generateMessage decides between short and long message length.
 */
@Service
public class MessageService {

    private final ShortMessageFormatter shortMessageFormatter;
    private final LongMessageFormatter longMessageFormatter;

    // Constructor injection
    public MessageService(ShortMessageFormatter shortMessageFormatter,
                          LongMessageFormatter longMessageFormatter) {
        this.shortMessageFormatter = shortMessageFormatter;
        this.longMessageFormatter = longMessageFormatter;
    }

    // Generate Message
    public String generateMessage(String type, String content) {

        if (type == null || type.trim().isEmpty()) {
            throw new RuntimeException("Message type is required. Use SHORT or LONG");
        }

        if (content == null || content.trim().isEmpty()) {
            throw new RuntimeException("Content cannot be empty");
        }

        // In here, the message length is decided.
        if ("SHORT".equalsIgnoreCase(type)) {
            return shortMessageFormatter.format(content);
        } else if ("LONG".equalsIgnoreCase(type)) {
            return longMessageFormatter.format(content);
        } else {
            throw new RuntimeException("Invalid type: " + type + ". Use SHORT or LONG");
        }
    }
}