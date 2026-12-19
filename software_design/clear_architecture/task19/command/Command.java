package clear_architecture.task19.command;

import clear_architecture.task19.model.RobotState;
import clear_architecture.task19.response.Response;
import clear_architecture.task19.response.Result;

public interface Command {

    Result<Response> interpret(RobotState robotState);

    Command next(Result<Response> result);
}
