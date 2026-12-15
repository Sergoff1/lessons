package clear_architecture.task14.command;

import clear_architecture.task14.model.RobotState;

import java.util.function.Consumer;

public interface RobotCommand {

    RobotState execute(RobotState state, Consumer<String> transfer);
}
