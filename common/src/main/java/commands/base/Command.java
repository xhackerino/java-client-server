package commands.base;

import exception.CommandException;

/**
 * Methods that every command has.
 */
public interface Command {
    /**
     * name of the command
     * @return name name of the command
     */
    String getName();

    /**
     * Description of the command
     * @return Description description of the command
     */
    String getDescription();

    boolean isAuthorizationNeeded();

    /**
     * Runs the command
     * @return whether it has finished
     * @throws CommandException if the command fails.
     */
    CommandResult execute(String[] args, User user, String ... additionalInput) throws CommandException;
}
