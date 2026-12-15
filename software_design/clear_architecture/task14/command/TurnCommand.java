package clear_architecture.task14.command;

import clear_architecture.task14.PureRobot;
import clear_architecture.task14.model.RobotState;

import java.util.function.Consumer;

public class TurnCommand implements RobotCommand {

    private final double angle;

    public TurnCommand(double angle) {
        this.angle = angle;
    }

    @Override
    public RobotState execute(RobotState state, Consumer<String> transfer) {
        return PureRobot.turn(transfer, angle, state);
    }
}
