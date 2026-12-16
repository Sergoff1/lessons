package clear_architecture.task15.command;

import clear_architecture.task15.model.RobotState;

public interface Command {

    RobotState execute(RobotState state);

    String log();
}
