package clear_architecture.task15.command;

import clear_architecture.task15.model.RobotState;

public class MoveCommand implements Command {

    private final int meters;

    public MoveCommand(int meters) {
        this.meters = meters;
    }

    @Override
    public RobotState execute(RobotState state) {
        return new RobotState(
                state.x() + meters * Math.cos(Math.toRadians(state.angle())),
                state.y() + meters * Math.sin(Math.toRadians(state.angle())),
                state.angle(),
                state.cleaningDevice());
    }

    @Override
    public String log() {
        return "MOVE " + meters;
    }
}
