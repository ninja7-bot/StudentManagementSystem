package com.training.studentmanagementsystem.component;

import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

/**
 * LongMessageFormatter
 * Creates detailed, formatted messages similar to Verbose.
 */
@Component
public class LongMessageFormatter {

    public String format(String content) {
        return "================================\n" +
                "DETAILED MESSAGE\n" +
                "Content: " + content + "\n" +
                "Time: " + LocalDateTime.now() + "\n" +
                "System: Student Management\n" +
                "================================";
    }
}
