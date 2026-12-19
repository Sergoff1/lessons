package clear_architecture.task21;

import clear_architecture.task21.model.Robot;

import java.util.List;

public class Client {

    public static void main(String[] args) {
        Robot robot = new RobotImpl();

        List<String> commands = List.of(
                "set brush",
                "start",
                "move 5",
                "turn 60",
                "move 10",
                "turn -60",
                "move 5",
                "stop");

        robot = robot.executeCommands(commands);

        System.out.println("------\n");

        System.out.println("Current position: " + robot.getPosition());
        System.out.println("Current angle: " + robot.getAngle());
        System.out.println("Current device: " + robot.getDevice());
    }
}
