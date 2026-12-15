package clear_architecture.task14.command;

import clear_architecture.task14.PureRobot;
import clear_architecture.task14.model.RobotState;

import java.util.function.Consumer;

public class MoveCommand implements RobotCommand {

    private final int meters;

    public MoveCommand(int meters) {
        this.meters = meters;
    }

    @Override
    public RobotState execute(RobotState state, Consumer<String> transfer) {
        return PureRobot.move(transfer, meters, state);
    }
}
