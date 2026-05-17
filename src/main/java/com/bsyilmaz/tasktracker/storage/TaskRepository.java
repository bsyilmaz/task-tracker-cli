package com.bsyilmaz.tasktracker.storage;

import com.bsyilmaz.tasktracker.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    Task add(String description);

    Optional<Task> findById(long id);

    List<Task> findAll();

    void update(Task task);

    boolean delete(long id);
}
