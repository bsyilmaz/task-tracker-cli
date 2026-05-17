package com.bsyilmaz.tasktracker.command;

import com.bsyilmaz.tasktracker.model.Task;
import com.bsyilmaz.tasktracker.storage.TaskRepository;

public final class AddCommand implements Command {

    private final TaskRepository repository;

    public AddCommand(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public String name() {
        return "add";
    }

    @Override
    public int execute(String[] args) {
        if (args.length == 0) {
            throw new IllegalArgumentException("kullanim: add <aciklama>");
        }
        String description = String.join(" ", args);
        Task task = repository.add(description);
        System.out.println("eklendi: #" + task.id() + " " + task.description());
        return 0;
    }
}
