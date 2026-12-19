package clear_architecture.task19.command;

import clear_architecture.task19.model.RobotState;
import clear_architecture.task19.response.MoveResponse;
import clear_architecture.task19.response.Response;
import clear_architecture.task19.response.Result;

public class MoveCommand implements Command {

    private final int distance;
    private final Command nextCommand;

    public MoveCommand(int distance, Command nextCommand) {
        this.distance = distance;
        this.nextCommand = nextCommand;
    }

    @Override
    public Result<Response> interpret(RobotState state) {
        double newX = state.x() + distance * Math.cos(Math.toRadians(state.angle()));
        double newY = state.y() + distance * Math.sin(Math.toRadians(state.angle()));

        MoveCheckResult checkResult = checkPosition(newX, newY);

        RobotState newState = new RobotState(
                checkResult.x,
                checkResult.y,
                state.angle(),
                state.cleaningDevice());

        Response response = new MoveResponse(distance, "OK".equals(checkResult.response));

        return new Result<>(response, newState);
    }

    @Override
    public Command next(Result<Response> result) {

        if (result.response() instanceof MoveResponse response) {
            return response.success() ? nextCommand : new StopCommand();
        }

        return nextCommand;
    }

    private MoveCheckResult checkPosition(double newX, double newY) {
        double constrainedX = Math.max(0, Math.min(100, newX));
        double constrainedY = Math.max(0, Math.min(100, newY));

        String response = (newX == constrainedX && newY == constrainedY)
                ? "OK"
                : "HIT_BARRIER";

        return new MoveCheckResult(constrainedX, constrainedY, response);
    }

    record MoveCheckResult(double x, double y, String response) {}
}
