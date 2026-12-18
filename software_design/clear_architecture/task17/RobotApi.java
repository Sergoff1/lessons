package clear_architecture.task17;

import clear_architecture.task17.model.CleaningDevice;
import clear_architecture.task17.model.RobotState;
import clear_architecture.task17.result.MoveCheckResult;
import clear_architecture.task17.result.MoveResponse;
import clear_architecture.task17.result.Result;
import clear_architecture.task17.result.SetDeviceResponse;

import java.util.List;
import java.util.function.BiFunction;

public class RobotApi {

    public static BiFunction<RobotState, List<String>, Result<RobotState, List<String>>> move(int meters) {
        return (state, log) -> {
            double newX = state.x() + meters * Math.cos(Math.toRadians(state.angle()));
            double newY = state.y() + meters * Math.sin(Math.toRadians(state.angle()));
            MoveCheckResult moveCheckResult = Validators.checkPosition(newX, newY);

            RobotState newState = new RobotState(
                    moveCheckResult.x(),
                    moveCheckResult.y(),
                    state.angle(),
                    state.cleaningDevice());

            if (moveCheckResult.response() == MoveResponse.OK) {
                log.add(String.format("POS %f, %f", newState.x(), newState.y()));
            } else {
                log.add(String.format("%s at %f, %f", MoveResponse.BARRIER, newState.x(), newState.y()));
            }

            return new Result<>(newState, log);
        };
    }

    public static BiFunction<RobotState, List<String>, Result<RobotState, List<String>>> turn(double angle) {
        return (state, log) -> {
            RobotState newState = new RobotState(
                    state.x(),
                    state.y(),
                    state.angle() + angle,
                    state.cleaningDevice());
            log.add("ANGLE " + newState.angle());
            return new Result<>(newState, log);
        };
    }

    public static BiFunction<RobotState, List<String>, Result<RobotState, List<String>>> set(CleaningDevice device) {
        return (state, log) -> {

            SetDeviceResponse setDeviceResponse = Validators.checkSetDevice(device);
            CleaningDevice newDevice = setDeviceResponse == SetDeviceResponse.OK ? device : state.cleaningDevice();

            RobotState newState = new RobotState(
                    state.x(),
                    state.y(),
                    state.angle(),
                    newDevice);

            if (setDeviceResponse == SetDeviceResponse.OK) {
                log.add("STATE " + newState.cleaningDevice());
            } else {
                log.add("ERROR " + setDeviceResponse + ". DEVICE not changed");
            }

            return new Result<>(newState, log);
        };
    }

    public static BiFunction<RobotState, List<String>, Result<RobotState, List<String>>> start() {
        return (state, log) -> {
            log.add("START");
            return new Result<>(state, log);
        };
    }

    public static BiFunction<RobotState, List<String>, Result<RobotState, List<String>>> stop() {
        return (state, log) -> {
            log.add("STOP");
            return new Result<>(state, log);
        };
    }
}
