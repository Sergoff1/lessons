package clear_architecture.task14.command;

import clear_architecture.task14.PureRobot;
import clear_architecture.task14.model.RobotState;

import java.util.function.Consumer;

public class StartCommand implements RobotCommand {

    @Override
    public RobotState execute(RobotState state, Consumer<String> transfer) {
        return PureRobot.start(transfer, state);
    }
}
