package clear_architecture.task16.command;

import clear_architecture.task16.event.Event;
import clear_architecture.task16.event.request.MoveRequestedEvent;

import java.util.List;

public class MoveCommand implements Command {

    private final int meters;

    public MoveCommand(int meters) {
        this.meters = meters;
    }

    @Override
    public List<Event> execute() {
        return List.of(new MoveRequestedEvent(meters));
    }

    @Override
    public String log() {
        return "MOVE " + meters;
    }
}
