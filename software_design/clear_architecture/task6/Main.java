package clear_architecture.task6;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        RobotApi robotApi = new RobotApi();

        robotApi.executeCommands(List.of(
                "set brush",
                "start",
                "move 5",
                "turn 60",
                "move 10",
                "turn -60",
                "move 5",
                "stop"));

        System.out.println(robotApi.getRobotPosition());
    }
}
