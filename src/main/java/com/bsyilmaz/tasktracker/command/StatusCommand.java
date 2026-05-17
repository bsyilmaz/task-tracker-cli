package com.bsyilmaz.tasktracker.command;

import com.bsyilmaz.tasktracker.model.Task;
import com.bsyilmaz.tasktracker.model.TaskStatus;
import com.bsyilmaz.tasktracker.storage.TaskRepository;

import java.time.Instant;

public final class StatusCommand implements Command {

    private final TaskRepository repository;

    public StatusCommand(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public String name() {
        return "status";
    }

    @Override
    public int execute(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException("kullanim: status <id> <todo|in-progress|done>");
        }
        long id = Long.parseLong(args[0]);
        TaskStatus newStatus = TaskStatus.parse(args[1]);
        Task task = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("gorev bulunamadi: #" + id));
        task.changeStatus(newStatus, Instant.now());
        repository.update(task);
        System.out.println("durum guncellendi: #" + id + " -> " + newStatus.asDisplay());
        return 0;
    }
}
