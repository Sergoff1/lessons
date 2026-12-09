package clear_architecture.task7;

import java.util.List;
import java.util.function.Consumer;

enum CleaningDevice { WATER, SOAP, BRUSH }

record RobotState(double x, double y, double angle, CleaningDevice cleaningDevice) {}

public class PureRobot {

    private RobotState move(Consumer<String> transfer, int meters, RobotState state) {
        RobotState newState = new RobotState(
                state.x() + meters * Math.cos(Math.toRadians(state.angle())),
                state.y() + meters * Math.sin(Math.toRadians(state.angle())),
                state.angle(),
                state.cleaningDevice());

        transfer.accept(String.format("POS %f, %f", newState.x(), newState.y()));
        return newState;
    }

    private RobotState turn(Consumer<String> transfer, double degrees, RobotState state) {
        RobotState newState = new RobotState(
                state.x(),
                state.y(),
                state.angle() + degrees,
                state.cleaningDevice());
        transfer.accept("ANGLE " + newState.angle());
        return newState;
    }

    private RobotState set(Consumer<String> transfer, CleaningDevice newDevice, RobotState state) {
        RobotState newState = new RobotState(
                state.x(),
                state.y(),
                state.angle(),
                newDevice);
        transfer.accept("STATE " + newState.cleaningDevice().toString().toLowerCase());
        return newState;
    }

    private RobotState start(Consumer<String> transfer, RobotState state) {
        transfer.accept("START WITH " + state.cleaningDevice().toString().toLowerCase());
        return state;
    }

    private RobotState stop(Consumer<String> transfer, RobotState state) {
        transfer.accept("STOP");
        return state;
    }

    public RobotState executeCommands(Consumer<String> transfer, List<String> commands, RobotState state) {
        for (String command : commands) {
            String[] cmd = command.split(" ");
            switch (cmd[0]) {
                case "move":
                    state = move(transfer, Integer.parseInt(cmd[1]), state);
                    break;
                case "turn":
                    state = turn(transfer, Double.parseDouble(cmd[1]), state);
                    break;
                case "set":
                    state = set(transfer, CleaningDevice.valueOf(cmd[1].toUpperCase()), state);
                    break;
                case "start":
                    state = start(transfer, state);
                    break;
                case "stop":
                    state = stop(transfer, state);
                    break;
            }
        }

        return state;
    }
}
