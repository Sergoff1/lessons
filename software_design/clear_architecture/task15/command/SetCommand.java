package clear_architecture.task15.command;

import clear_architecture.task15.model.CleaningDevice;
import clear_architecture.task15.model.RobotState;

public class SetCommand implements Command {

    private final CleaningDevice cleaningDevice;

    public SetCommand(CleaningDevice cleaningDevice) {
        this.cleaningDevice = cleaningDevice;
    }

    @Override
    public RobotState execute(RobotState state) {
        return new RobotState(
                state.x(),
                state.y(),
                state.angle(),
                cleaningDevice);
    }

    @Override
    public String log() {
        return "SET_STATE " + cleaningDevice;
    }
}
