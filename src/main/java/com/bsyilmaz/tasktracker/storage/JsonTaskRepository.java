package com.bsyilmaz.tasktracker.storage;

import com.bsyilmaz.tasktracker.model.Task;
import com.bsyilmaz.tasktracker.model.TaskStatus;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class JsonTaskRepository implements TaskRepository {

    private final Path storage;
    private final Clock clock;

    public JsonTaskRepository(Path storage) {
        this(storage, Clock.systemUTC());
    }

    public JsonTaskRepository(Path storage, Clock clock) {
        this.storage = storage;
        this.clock = clock;
    }

    @Override
    public Task add(String description) {
        List<Task> tasks = readAll();
        long nextId = tasks.stream().mapToLong(Task::id).max().orElse(0L) + 1;
        Task task = Task.newTask(nextId, description, clock.instant());
        tasks.add(task);
        writeAll(tasks);
        return task;
    }

    @Override
    public Optional<Task> findById(long id) {
        return readAll().stream().filter(task -> task.id() == id).findFirst();
    }

    @Override
    public List<Task> findAll() {
        List<Task> tasks = readAll();
        tasks.sort(Comparator.comparingLong(Task::id));
        return tasks;
    }

    @Override
    public void update(Task task) {
        List<Task> tasks = readAll();
        boolean replaced = false;
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).id() == task.id()) {
                tasks.set(i, task);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            throw new IllegalArgumentException("task not found: " + task.id());
        }
        writeAll(tasks);
    }

    @Override
    public boolean delete(long id) {
        List<Task> tasks = readAll();
        boolean removed = tasks.removeIf(task -> task.id() == id);
        if (removed) {
            writeAll(tasks);
        }
        return removed;
    }

    private List<Task> readAll() {
        if (!Files.exists(storage)) {
            return new ArrayList<>();
        }
        try {
            String content = Files.readString(storage, StandardCharsets.UTF_8).trim();
            if (content.isEmpty()) {
                return new ArrayList<>();
            }
            Object parsed = Json.parse(content);
            if (!(parsed instanceof List<?> raw)) {
                throw new IllegalStateException("storage file root must be a JSON array");
            }
            List<Task> tasks = new ArrayList<>(raw.size());
            for (Object item : raw) {
                tasks.add(toTask(item));
            }
            return tasks;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void writeAll(List<Task> tasks) {
        try {
            ensureParentExists();
            String serialized = serialize(tasks);
            Files.writeString(storage, serialized, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void ensureParentExists() throws IOException {
        Path parent = storage.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
    }

    private static Task toTask(Object raw) {
        if (!(raw instanceof Map<?, ?> map)) {
            throw new IllegalStateException("each task entry must be a JSON object");
        }
        long id = ((Number) map.get("id")).longValue();
        String description = (String) map.get("description");
        TaskStatus status = TaskStatus.valueOf((String) map.get("status"));
        Instant createdAt = Instant.parse((String) map.get("createdAt"));
        Instant updatedAt = Instant.parse((String) map.get("updatedAt"));
        return new Task(id, description, status, createdAt, updatedAt);
    }

    private static String serialize(List<Task> tasks) {
        if (tasks.isEmpty()) {
            return "[]\n";
        }
        StringBuilder out = new StringBuilder();
        out.append("[\n");
        for (int i = 0; i < tasks.size(); i++) {
            out.append("  ").append(serializeTask(tasks.get(i)));
            if (i < tasks.size() - 1) {
                out.append(',');
            }
            out.append('\n');
        }
        out.append("]\n");
        return out.toString();
    }

    private static String serializeTask(Task task) {
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("id", Long.toString(task.id()));
        fields.put("description", Json.escape(task.description()));
        fields.put("status", Json.escape(task.status().name()));
        fields.put("createdAt", Json.escape(task.createdAt().toString()));
        fields.put("updatedAt", Json.escape(task.updatedAt().toString()));

        StringBuilder out = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            if (!first) out.append(", ");
            out.append(Json.escape(entry.getKey())).append(": ").append(entry.getValue());
            first = false;
        }
        out.append('}');
        return out.toString();
    }
}
