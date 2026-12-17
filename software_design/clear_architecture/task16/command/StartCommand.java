package clear_architecture.task16.command;

import clear_architecture.task16.event.Event;
import clear_architecture.task16.event.request.StartRequestedEvent;

import java.util.List;

public class StartCommand implements Command {

    @Override
    public List<Event> execute() {
        return List.of(new StartRequestedEvent());
    }

    @Override
    public String log() {
        return "START";
    }
}
