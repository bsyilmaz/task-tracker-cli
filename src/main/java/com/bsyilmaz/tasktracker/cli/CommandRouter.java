package com.bsyilmaz.tasktracker.cli;

import com.bsyilmaz.tasktracker.command.AddCommand;
import com.bsyilmaz.tasktracker.command.Command;
import com.bsyilmaz.tasktracker.command.DeleteCommand;
import com.bsyilmaz.tasktracker.command.HelpCommand;
import com.bsyilmaz.tasktracker.command.ListCommand;
import com.bsyilmaz.tasktracker.command.StatusCommand;
import com.bsyilmaz.tasktracker.command.UpdateCommand;
import com.bsyilmaz.tasktracker.storage.TaskRepository;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class CommandRouter {

    private final Map<String, Command> commands = new HashMap<>();
    private final Command helpCommand;

    public CommandRouter(TaskRepository repository) {
        register(new AddCommand(repository));
        register(new ListCommand(repository));
        register(new UpdateCommand(repository));
        register(new DeleteCommand(repository));
        register(new StatusCommand(repository));
        this.helpCommand = new HelpCommand();
        register(this.helpCommand);
    }

    public int dispatch(String[] args) {
        if (args.length == 0) {
            return helpCommand.execute(new String[0]);
        }
        String name = args[0].toLowerCase();
        Command command = commands.get(name);
        if (command == null) {
            System.err.println("unknown command: " + name);
            helpCommand.execute(new String[0]);
            return 1;
        }
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        try {
            return command.execute(rest);
        } catch (IllegalArgumentException e) {
            System.err.println("hata: " + e.getMessage());
            return 1;
        } catch (RuntimeException e) {
            System.err.println("beklenmeyen hata: " + e.getMessage());
            return 2;
        }
    }

    private void register(Command command) {
        commands.put(command.name(), command);
    }
}
