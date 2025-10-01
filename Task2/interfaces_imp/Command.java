package Task2.interfaces_imp;

import Task2.commands.CommandResult;

/**
 * Command Pattern - Interface for user commands
 */
public interface Command {
    CommandResult execute();

    String getDescription();
}
