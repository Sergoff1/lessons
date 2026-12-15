package clear_architecture.task14.command;

import clear_architecture.task14.PureRobot;
import clear_architecture.task14.model.CleaningDevice;
import clear_architecture.task14.model.RobotState;

import java.util.function.Consumer;

public class SetCommand implements RobotCommand {

    private final CleaningDevice cleaningDevice;

    public SetCommand(CleaningDevice cleaningDevice) {
        this.cleaningDevice = cleaningDevice;
    }

    @Override
    public RobotState execute(RobotState state, Consumer<String> transfer) {
        return PureRobot.set(transfer, cleaningDevice, state);
    }
}
