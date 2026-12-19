package clear_architecture.task19.command;

import clear_architecture.task19.model.RobotState;
import clear_architecture.task19.response.Response;
import clear_architecture.task19.response.Result;

public class StopCommand implements Command {

    @Override
    public Result<Response> interpret(RobotState robotState) {
        return null;
    }

    @Override
    public Command next(Result<Response> result) {
        return null;
    }
}
