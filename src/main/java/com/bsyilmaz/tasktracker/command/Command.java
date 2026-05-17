package com.bsyilmaz.tasktracker.command;

public interface Command {

    String name();

    int execute(String[] args);
}
