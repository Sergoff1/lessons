package clear_architecture.task13;

import java.util.function.Consumer;

public class RobotApi {

    private final Consumer<String> transferToRobot = System.out::println;

    public StateMonad<RobotState, Void> move(int meters) {
        return new StateMonad<>(s -> new StateMonad.Result<>(null, PureRobot.move(transferToRobot, meters, s)));
    }

    public StateMonad<RobotState, Void> turn(double degrees) {
        return new StateMonad<>(s -> new StateMonad.Result<>(null, PureRobot.turn(transferToRobot, degrees, s)));
    }

    public StateMonad<RobotState, Void> set(CleaningDevice cleaningDevice) {
        return new StateMonad<>(s -> new StateMonad.Result<>(null, PureRobot.set(transferToRobot, cleaningDevice, s)));
    }

    public StateMonad<RobotState, Void> start() {
        return new StateMonad<>(s -> new StateMonad.Result<>(null, PureRobot.start(transferToRobot, s)));
    }

    public StateMonad<RobotState, Void> stop() {
        return new StateMonad<>(s -> new StateMonad.Result<>(null, PureRobot.stop(transferToRobot, s)));
    }
}
