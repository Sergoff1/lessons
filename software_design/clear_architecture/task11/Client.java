package clear_architecture.task11;

import java.util.List;

public class Client {

    public static void main(String[] args) {
        RobotApi robotApi = new RobotApi();

        List<String> commandList = List.of(
                "set brush",
                "start",
                "move 5",
                "turn 60",
                "move 10",
                "turn -60",
                "move 5",
                "stop");

        commandList.forEach(robotApi::make);
    }
}
