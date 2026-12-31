package commands;

import commands.base.Command;
import commands.base.CommandResult;
import commands.base.User;
import exception.CommandException;
import manager.CollectionManager;

/**
 * The 'exit' command. Ends the program.
 */
public class Exit implements Command {
    CollectionManager collectionManager;

    /**
     * Command constructor.
     * @param cm the collection manager.
     */
    public Exit(CollectionManager cm) {
        this.collectionManager = cm;
    }
    @Override
    public String getName() {
        return "exit";
    }

    @Override
    public String getDescription() {
        return "end of program";
    }

    @Override
    public boolean isAuthorizationNeeded() {
        return false;
    }

    @Override
    public CommandResult execute(String[] args, User user, String... additionalInput) throws CommandException {
        return collectionManager.exit();
    }
}
