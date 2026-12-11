package clear_architecture.task10;

import java.util.List;
import java.util.function.Consumer;

public class Client {

    public static void main(String[] args) {
        RobotApi robotApi = new RobotApi();

        Consumer<String> transfer = System.out::println;
        List<String> commandList = List.of(
                "set brush",
                "start",
                "move 5",
                "turn 60",
                "move 10",
                "turn -60",
                "move 5",
                "stop");
        RobotState robotState = new RobotState(0, 0, 0, CleaningDevice.WATER);

        robotState = robotApi.executeCommands(PureRobot::executeCommands,
                transfer,
                commandList,
                robotState);

        robotState = robotApi.set(PureRobot::set,
                transfer,
                CleaningDevice.WATER,
                robotState);
    }
}
