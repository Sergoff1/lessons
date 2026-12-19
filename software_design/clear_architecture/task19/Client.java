package clear_architecture.task19;

import clear_architecture.task19.command.Command;
import clear_architecture.task19.command.MoveCommand;
import clear_architecture.task19.command.SetCommand;
import clear_architecture.task19.command.StopCommand;
import clear_architecture.task19.command.TurnCommand;
import clear_architecture.task19.model.CleaningDevice;
import clear_architecture.task19.model.RobotState;

public class Client {

    public static void main(String[] args) {

        Command command = new MoveCommand(100,
                new TurnCommand(90,
                        new SetCommand(CleaningDevice.SOAP,
                                new MoveCommand(50,
                                        new StopCommand()))));

        RobotState result = Interpreter.interpret(command);

        System.out.println(result);

        Command commandWithError = new MoveCommand(150,
                new TurnCommand(-90,
                        new SetCommand(CleaningDevice.SOAP,
                                new MoveCommand(50,
                                        new StopCommand()))));

        result = Interpreter.interpret(commandWithError);

        System.out.println(result);
    }
}
