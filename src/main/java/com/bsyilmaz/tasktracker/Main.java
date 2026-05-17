package com.bsyilmaz.tasktracker;

import com.bsyilmaz.tasktracker.cli.CommandRouter;
import com.bsyilmaz.tasktracker.storage.JsonTaskRepository;
import com.bsyilmaz.tasktracker.storage.TaskRepository;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class Main {

    private Main() {}

    public static void main(String[] args) {
        Path storage = resolveStoragePath();
        TaskRepository repository = new JsonTaskRepository(storage);
        CommandRouter router = new CommandRouter(repository);

        int exitCode = router.dispatch(args);
        System.exit(exitCode);
    }

    private static Path resolveStoragePath() {
        String override = System.getenv("TASK_TRACKER_FILE");
        if (override != null && !override.isBlank()) {
            return Paths.get(override);
        }
        String home = System.getProperty("user.home");
        return Paths.get(home, ".task-tracker", "tasks.json");
    }
}
