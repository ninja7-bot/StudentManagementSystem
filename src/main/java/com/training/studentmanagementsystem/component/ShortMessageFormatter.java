package com.training.studentmanagementsystem.component;

import org.springframework.stereotype.Component;

/**
 * ShortMessageFormatter
 * Creates short, brief demo messages
 */
@Component
public class ShortMessageFormatter {

    public String format(String content) {
        return "MSG: " + content;
    }
}
