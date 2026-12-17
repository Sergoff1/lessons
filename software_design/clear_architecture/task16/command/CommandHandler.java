package clear_architecture.task16.command;

import clear_architecture.task16.EventStore;
import clear_architecture.task16.event.Event;

import java.util.List;

public class CommandHandler {

    private final EventStore eventStore;

    public CommandHandler(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void handleCommand(Long robotId, Command command) {
        List<Event> eventList = command.execute();

        if (!eventList.isEmpty()) {
            eventStore.addEvents(robotId, eventList);
        }
    }
}
