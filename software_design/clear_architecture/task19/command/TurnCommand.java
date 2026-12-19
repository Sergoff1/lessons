package clear_architecture.task19.command;

import clear_architecture.task19.model.RobotState;
import clear_architecture.task19.response.Response;
import clear_architecture.task19.response.Result;
import clear_architecture.task19.response.TurnResponse;

public class TurnCommand implements Command {

    private final int angle;
    private final Command nextCommand;

    public TurnCommand(int angle, Command nextCommand) {
        this.angle = angle;
        this.nextCommand = nextCommand;
    }


    @Override
    public Result<Response> interpret(RobotState state) {
        RobotState newState = new RobotState(
                state.x(),
                state.y(),
                state.angle() + angle,
                state.cleaningDevice());

        Response response = new TurnResponse(angle, true);

        return new Result<>(response, newState);
    }

    @Override
    public Command next(Result<Response> result) {
        return nextCommand;
    }
}
