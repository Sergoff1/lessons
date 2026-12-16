package clear_architecture.task15.command;

import clear_architecture.task15.model.RobotState;

public class TurnCommand implements Command {

    private final double angle;

    public TurnCommand(double angle) {
        this.angle = angle;
    }

    @Override
    public RobotState execute(RobotState state) {
        return new RobotState(
                state.x(),
                state.y(),
                state.angle() + angle,
                state.cleaningDevice());
    }

    @Override
    public String log() {
        return "TURN " + angle;
    }
}
