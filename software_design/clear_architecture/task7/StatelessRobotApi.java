package clear_architecture.task7;

import java.util.List;
import java.util.function.Consumer;

public class StatelessRobotApi {

    private Consumer<String> transfer;
    private PureRobot robot;

    public StatelessRobotApi() {
        transfer = System.out::println;
        robot = new PureRobot();
    }

    public RobotState executeCommands(List<String> commands, RobotState robotState) {
        return robot.executeCommands(transfer, commands, robotState);
    }
}
