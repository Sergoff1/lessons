package clear_architecture.task15.command;

import clear_architecture.task15.EventStore;
import clear_architecture.task15.model.RobotState;

public class CommandHandler {

    private final EventStore eventStore;

    public CommandHandler(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void handleCommand(Command command) {
        RobotState currentState = eventStore.getCurrentState();

        command.execute(currentState);

        eventStore.addEvent(command);
    }
}
