package com.pancakelab.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Provides lightweight console-based logging for the Pancake Lab application.
 * No external dependencies. Intended to replace System.out.println calls.
 */
public final class OrderLog {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private OrderLog() {
    }

    public static void info(String message) {
        log("INFO", message);
    }

    public static void error(String message) {
        log("ERROR", message);
    }

    private static void log(String level, String message) {
        String time = LocalDateTime.now().format(FORMATTER);
        String thread = Thread.currentThread().getName();
        System.out.println("[" + time + "] [" + thread + "] [" + level + "] " + message);
    }
}
