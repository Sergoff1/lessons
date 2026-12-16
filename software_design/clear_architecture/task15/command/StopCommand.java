package clear_architecture.task15.command;

import clear_architecture.task15.model.RobotState;

public class StopCommand implements Command {

    @Override
    public RobotState execute(RobotState state) {
        return state;
    }

    @Override
    public String log() {
        return "STOP";
    }
}
