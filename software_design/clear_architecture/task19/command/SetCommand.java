package clear_architecture.task19.command;

import clear_architecture.task19.model.CleaningDevice;
import clear_architecture.task19.model.RobotState;
import clear_architecture.task19.response.Response;
import clear_architecture.task19.response.Result;
import clear_architecture.task19.response.StateResponse;

public class SetCommand implements Command {

    private final CleaningDevice cleaningDevice;
    private final Command nextCommand;

    public SetCommand(CleaningDevice cleaningDevice, Command nextCommand) {
        this.cleaningDevice = cleaningDevice;
        this.nextCommand = nextCommand;
    }

    @Override
    public Result<Response> interpret(RobotState state) {
        RobotState newState = new RobotState(
                state.x(),
                state.y(),
                state.angle(),
                cleaningDevice);

        Response response = new StateResponse(cleaningDevice, true);

        return new Result<>(response, newState);
    }

    @Override
    public Command next(Result<Response> result) {
        return nextCommand;
    }
}
