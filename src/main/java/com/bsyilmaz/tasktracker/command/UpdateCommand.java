package com.bsyilmaz.tasktracker.command;

import com.bsyilmaz.tasktracker.model.Task;
import com.bsyilmaz.tasktracker.storage.TaskRepository;

import java.time.Instant;
import java.util.Arrays;

public final class UpdateCommand implements Command {

    private final TaskRepository repository;

    public UpdateCommand(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public String name() {
        return "update";
    }

    @Override
    public int execute(String[] args) {
        if (args.length < 2) {
            throw new IllegalArgumentException("kullanim: update <id> <yeni aciklama>");
        }
        long id = parseId(args[0]);
        String newDescription = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        Task task = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("gorev bulunamadi: #" + id));
        task.rename(newDescription, Instant.now());
        repository.update(task);
        System.out.println("guncellendi: #" + task.id());
        return 0;
    }

    private static long parseId(String raw) {
        try {
            return Long.parseLong(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("gecersiz id: " + raw);
        }
    }
}
