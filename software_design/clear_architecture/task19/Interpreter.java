package clear_architecture.task19;

import clear_architecture.task19.command.Command;
import clear_architecture.task19.command.StopCommand;
import clear_architecture.task19.model.CleaningDevice;
import clear_architecture.task19.model.RobotState;
import clear_architecture.task19.response.Response;
import clear_architecture.task19.response.Result;

public class Interpreter {

    public static RobotState interpret(Command command) {
        RobotState initialState = new RobotState(0, 0, 0, CleaningDevice.WATER);
        Result<Response> result = new Result<>(null, initialState);

        while (command != null && !(command instanceof StopCommand)) {
            result = command.interpret(result.robotState());
            command = command.next(result);
        }

        return result.robotState();
    }
}
