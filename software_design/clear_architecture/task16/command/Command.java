package clear_architecture.task16.command;

import clear_architecture.task16.event.Event;

import java.util.List;

public interface Command {

    List<Event> execute();

    String log();
}
