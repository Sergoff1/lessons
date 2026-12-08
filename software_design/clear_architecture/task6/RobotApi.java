package clear_architecture.task6;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.function.Consumer;

public class RobotApi {

    private RobotState robotState;
    private Consumer<String> transfer;
    private PureRobot robot;

    public RobotApi() {
        transfer = System.out::println;
        robotState = new RobotState(0, 0, 0, CleaningDevice.WATER);
        robot = new PureRobot();
    }

    public void executeCommands(List<String> commands) {
        robotState = robot.executeCommands(transfer, commands, robotState);
    }

    public Point2D getRobotPosition() {
        return new Point2D.Double(robotState.x(), robotState.y());
    }

    public double getRobotAngle() {
        return robotState.angle();
    }

    public CleaningDevice getRobotDevice() {
        return robotState.cleaningDevice();
    }
}
