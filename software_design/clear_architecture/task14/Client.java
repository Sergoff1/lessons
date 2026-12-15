package clear_architecture.task14;

import clear_architecture.task14.command.CommandExecutor;
import clear_architecture.task14.command.MoveCommand;
import clear_architecture.task14.command.SetCommand;
import clear_architecture.task14.command.StartCommand;
import clear_architecture.task14.command.StopCommand;
import clear_architecture.task14.command.TurnCommand;
import clear_architecture.task14.model.CleaningDevice;
import clear_architecture.task14.model.RobotState;

public class Client {

    public static void main(String[] args) {
        CommandExecutor commandExecutor = new CommandExecutor();

        commandExecutor.add(new MoveCommand(100));
        commandExecutor.add(new TurnCommand(-90));
        commandExecutor.add(new SetCommand(CleaningDevice.SOAP));
        commandExecutor.add(new StartCommand());
        commandExecutor.add(new MoveCommand(50));
        commandExecutor.add(new StopCommand());

        commandExecutor.executeCommands(new RobotState(0, 0, 0, CleaningDevice.WATER));
    }
}
