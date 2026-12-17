package clear_architecture.task16.command;

import clear_architecture.task16.event.Event;
import clear_architecture.task16.event.request.TurnRequestedEvent;

import java.util.List;

public class TurnCommand implements Command {

    private final double angle;

    public TurnCommand(double angle) {
        this.angle = angle;
    }

    @Override
    public List<Event> execute() {
        return List.of(new TurnRequestedEvent(angle));
    }

    @Override
    public String log() {
        return "TURN " + angle;
    }
}
