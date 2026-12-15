package clear_architecture.task14.command;

import clear_architecture.task14.model.RobotState;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class CommandExecutor {

    private final Consumer<String> transfer;
    private final List<RobotCommand> commands;

    public CommandExecutor() {
        this.transfer = System.out::println;
        this.commands = new ArrayList<>();
    }

    public void add(RobotCommand command) {
        commands.add(command);
    }

    public RobotState executeCommands(RobotState initialState) {
        RobotState state = initialState;
        for (RobotCommand command : commands) {
            state = command.execute(state, transfer);
        }

        commands.clear();
        return state;
    }
}
