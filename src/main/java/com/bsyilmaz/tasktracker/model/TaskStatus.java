package com.bsyilmaz.tasktracker.model;

import java.util.Locale;

public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE;

    public static TaskStatus parse(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("status cannot be null");
        }
        String normalized = raw.trim().toUpperCase(Locale.ROOT).replace('-', '_');
        try {
            return TaskStatus.valueOf(normalized);
        } catch (IllegalArgumentException ignored) {
            throw new IllegalArgumentException("unknown status: " + raw);
        }
    }

    public String asDisplay() {
        return name().toLowerCase(Locale.ROOT).replace('_', '-');
    }
}
