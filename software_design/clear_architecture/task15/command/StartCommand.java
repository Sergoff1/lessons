package clear_architecture.task15.command;

import clear_architecture.task15.model.RobotState;

public class StartCommand implements Command {

    @Override
    public RobotState execute(RobotState state) {
        return state;
    }

    @Override
    public String log() {
        return "START";
    }
}
