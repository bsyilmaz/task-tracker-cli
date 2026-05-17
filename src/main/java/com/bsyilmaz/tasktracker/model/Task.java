package com.bsyilmaz.tasktracker.model;

import java.time.Instant;
import java.util.Objects;

public final class Task {

    private final long id;
    private String description;
    private TaskStatus status;
    private final Instant createdAt;
    private Instant updatedAt;

    public Task(long id, String description, TaskStatus status, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.description = requireNonBlank(description);
        this.status = Objects.requireNonNull(status, "status");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static Task newTask(long id, String description, Instant now) {
        return new Task(id, description, TaskStatus.TODO, now, now);
    }

    public long id() {
        return id;
    }

    public String description() {
        return description;
    }

    public TaskStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    public void rename(String newDescription, Instant now) {
        this.description = requireNonBlank(newDescription);
        this.updatedAt = now;
    }

    public void changeStatus(TaskStatus newStatus, Instant now) {
        this.status = Objects.requireNonNull(newStatus, "status");
        this.updatedAt = now;
    }

    private static String requireNonBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("description cannot be empty");
        }
        return value.trim();
    }
}
