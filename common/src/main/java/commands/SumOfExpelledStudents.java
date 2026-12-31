package commands;

import commands.base.Command;
import commands.base.CommandResult;
import commands.base.User;
import exception.CommandException;
import manager.CollectionManager;


/**
 * The 'sum_of_expelled_students' command. Prints the sum of expelledStudents over the whole collection.
 */
public class SumOfExpelledStudents implements Command {
    CollectionManager collectionManager;

    /**
     * Command constructor.
     * @param collectionManager the collection manager.
     */
    public SumOfExpelledStudents(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public String getName() {
        return "sum_of_expelled_students";
    }

    @Override
    public String getDescription() {
        return "prints the sum of the expelledStudents field of all elements in the collection.";
    }

    @Override
    public boolean isAuthorizationNeeded() {
        return true;
    }

    @Override
    public CommandResult execute(String[] args, User user, String... additionalInput) throws CommandException {
        try {
            return collectionManager.sumOfExpelledStudents();
        } catch (java.sql.SQLException throwables) {
            return new CommandResult(throwables.getMessage());
        }
    }
}
