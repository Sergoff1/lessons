package clear_architecture.task21;

import clear_architecture.task21.model.CleaningDevice;
import clear_architecture.task21.model.Robot;
import clear_architecture.task21.model.RobotState;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.function.Consumer;

public class RobotImpl implements Robot {

    private final RobotState robotState;
    private final Consumer<String> transfer = System.out::println;

    public RobotImpl() {
        robotState = new RobotState(0, 0, 0, CleaningDevice.WATER);
    }

    private RobotImpl(RobotState robotState) {
        this.robotState = robotState;
    }

    @Override
    public Robot executeCommands(List<String> commands) {
        RobotState currentState = robotState;
        for (String command : commands) {
            String[] cmd = command.split(" ");
            switch (cmd[0]) {
                case "move":
                    currentState = move(transfer, Integer.parseInt(cmd[1]), currentState);
                    break;
                case "turn":
                    currentState = turn(transfer, Integer.parseInt(cmd[1]), currentState);
                    break;
                case "set":
                    currentState = setDevice(transfer, CleaningDevice.valueOf(cmd[1].toUpperCase()), currentState);
                    break;
                case "start":
                    start(transfer);
                    break;
                case "stop":
                    stop(transfer);
                    break;
            }
        }

        return new RobotImpl(currentState);
    }

    @Override
    public Point2D getPosition() {
        return new Point2D.Double(robotState.x(), robotState.y());
    }

    @Override
    public int getAngle() {
        return robotState.angle();
    }

    @Override
    public CleaningDevice getDevice() {
        return robotState.cleaningDevice();
    }

    private RobotState move(Consumer<String> transfer, int distance, RobotState state) {
        RobotState newState = new RobotState(
                state.x() + distance * Math.cos(Math.toRadians(state.angle())),
                state.y() + distance * Math.sin(Math.toRadians(state.angle())),
                state.angle(),
                state.cleaningDevice());

        transfer.accept(String.format("POS %f, %f", newState.x(), newState.y()));
        return newState;
    }

    private RobotState turn(Consumer<String> transfer, int degrees, RobotState state) {
        RobotState newState = new RobotState(
                state.x(),
                state.y(),
                state.angle() + degrees,
                state.cleaningDevice());
        transfer.accept("ANGLE " + newState.angle());
        return newState;
    }

    private RobotState setDevice(Consumer<String> transfer, CleaningDevice cleaningDevice, RobotState state) {
        RobotState newState = new RobotState(
                state.x(),
                state.y(),
                state.angle(),
                cleaningDevice);
        transfer.accept("STATE " + newState.cleaningDevice().toString().toLowerCase());
        return newState;
    }

    private void start(Consumer<String> transfer) {
        transfer.accept("START WITH " + robotState.cleaningDevice().toString().toLowerCase());
    }

    private void stop(Consumer<String> transfer) {
        transfer.accept("STOP");
    }
}
