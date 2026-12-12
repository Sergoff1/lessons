package clear_architecture.task11;

import java.util.function.Consumer;
import java.util.function.Function;

public class RobotApi {

    private RobotState robotState;
    private Consumer<String> transferToCleaner;
    private Function<String, RobotState> mainFunction;

    public RobotApi() {
        robotState = new RobotState(0, 0, 0, CleaningDevice.WATER);
        transferToCleaner = System.out::println;
        mainFunction = command -> {
            String[] cmd = command.split(" ");
            return switch (cmd[0]) {
                case "move" -> PureRobot.move(transferToCleaner, Integer.parseInt(cmd[1]), robotState);
                case "turn" -> PureRobot.turn(transferToCleaner, Double.parseDouble(cmd[1]), robotState);
                case "set" -> PureRobot.set(transferToCleaner, CleaningDevice.valueOf(cmd[1].toUpperCase()), robotState);
                case "start" -> PureRobot.start(transferToCleaner, robotState);
                case "stop" -> PureRobot.stop(transferToCleaner, robotState);
                default -> throw new IllegalStateException("Unexpected command: " + cmd[0]);
            };
        };
    }

    public RobotState make(String command) {
        robotState = mainFunction.apply(command);
        return robotState;
    }

}
