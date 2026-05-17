package com.bsyilmaz.tasktracker.command;

import com.bsyilmaz.tasktracker.model.Task;
import com.bsyilmaz.tasktracker.model.TaskStatus;
import com.bsyilmaz.tasktracker.storage.TaskRepository;

import java.util.List;

public final class ListCommand implements Command {

    private final TaskRepository repository;

    public ListCommand(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public String name() {
        return "list";
    }

    @Override
    public int execute(String[] args) {
        TaskStatus filter = parseFilter(args);
        List<Task> tasks = repository.findAll();
        if (filter != null) {
            tasks = tasks.stream().filter(task -> task.status() == filter).toList();
        }
        if (tasks.isEmpty()) {
            System.out.println("hic gorev yok");
            return 0;
        }
        for (Task task : tasks) {
            System.out.printf("#%d  [%s]  %s%n", task.id(), task.status().asDisplay(), task.description());
        }
        return 0;
    }

    private static TaskStatus parseFilter(String[] args) {
        if (args.length == 0) {
            return null;
        }
        if (args.length == 1) {
            return TaskStatus.parse(args[0]);
        }
        throw new IllegalArgumentException("kullanim: list [todo|in-progress|done]");
    }
}
