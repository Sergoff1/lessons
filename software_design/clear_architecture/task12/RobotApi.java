package clear_architecture.task12;

import java.util.Deque;
import java.util.LinkedList;
import java.util.function.Consumer;

public class RobotApi {

    private RobotState state;
    private Consumer<String> transferToRobot;
    private Deque<String> paramStack;

    public RobotApi() {
        state = new RobotState(0, 0, 0, CleaningDevice.WATER);
        transferToRobot = System.out::println;
        paramStack = new LinkedList<>();
    }

    public RobotState make(String commandStream) {
        for (String token : commandStream.split(" ")) {
            switch (token) {
                case "move" -> state = PureRobot.move(transferToRobot, Integer.parseInt(paramStack.pop()), state);
                case "turn" -> state = PureRobot.turn(transferToRobot, Double.parseDouble(paramStack.pop()), state);
                case "set" -> state = PureRobot.set(transferToRobot, CleaningDevice.valueOf(paramStack.pop().toUpperCase()), state);
                case "start" -> PureRobot.start(transferToRobot, state);
                case "stop" -> PureRobot.stop(transferToRobot, state);
                default -> paramStack.push(token);
            }
        }

        return state;
    }

}
