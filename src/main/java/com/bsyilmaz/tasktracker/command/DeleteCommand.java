package com.bsyilmaz.tasktracker.command;

import com.bsyilmaz.tasktracker.storage.TaskRepository;

public final class DeleteCommand implements Command {

    private final TaskRepository repository;

    public DeleteCommand(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public String name() {
        return "delete";
    }

    @Override
    public int execute(String[] args) {
        if (args.length != 1) {
            throw new IllegalArgumentException("kullanim: delete <id>");
        }
        long id = parseId(args[0]);
        boolean removed = repository.delete(id);
        if (!removed) {
            throw new IllegalArgumentException("gorev bulunamadi: #" + id);
        }
        System.out.println("silindi: #" + id);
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
