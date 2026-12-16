package clear_architecture.task15;

import clear_architecture.task15.command.Command;
import clear_architecture.task15.model.CleaningDevice;
import clear_architecture.task15.model.RobotState;

import java.util.ArrayList;
import java.util.List;

public class EventStore {

    private final List<Command> events;

    public EventStore() {
        events = new ArrayList<>();
    }

    public void addEvent(Command command) {
        events.add(command);
    }

    public List<Command> getEvents() {
        return new ArrayList<>(events);
    }

    public RobotState getCurrentState() {
        RobotState state = new RobotState(0, 0, 0, CleaningDevice.WATER);

        for (Command command : events) {
            state = command.execute(state);
        }

        return state;
    }
}
