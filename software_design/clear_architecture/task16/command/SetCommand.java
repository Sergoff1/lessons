package clear_architecture.task16.command;

import clear_architecture.task16.event.Event;
import clear_architecture.task16.event.request.SetDeviceRequestedEvent;
import clear_architecture.task16.model.CleaningDevice;

import java.util.List;

public class SetCommand implements Command {

    private final CleaningDevice cleaningDevice;

    public SetCommand(CleaningDevice cleaningDevice) {
        this.cleaningDevice = cleaningDevice;
    }

    @Override
    public List<Event> execute() {
        return List.of(new SetDeviceRequestedEvent(cleaningDevice));
    }

    @Override
    public String log() {
        return "SET_STATE " + cleaningDevice;
    }
}
