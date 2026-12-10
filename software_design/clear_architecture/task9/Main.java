package clear_architecture.task9;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        RobotApi robotApi = new SimpleRobotApi();

        robotApi.executeCommands(List.of(
                "set brush",
                "start",
                "move 5",
                "turn 60",
                "move 10",
                "turn -60",
                "move 5",
                "stop"));
    }
}
