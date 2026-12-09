package clear_architecture.task7;

import clear_architecture.task6.RobotApi;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        StatelessRobotApi statelessRobotApi = new StatelessRobotApi();

        RobotState state = new RobotState(0, 0, 0, CleaningDevice.WATER);

        statelessRobotApi.executeCommands(List.of(
                "set brush",
                "start",
                "move 5",
                "turn 60",
                "move 10",
                "turn -60",
                "move 5",
                "stop"), state);

    }
}
