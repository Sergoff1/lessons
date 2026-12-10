package clear_architecture.task9;

import java.awt.geom.Point2D;
import java.util.List;

public class SimpleRobotApi implements RobotApi {

    private RobotState robotState;
    private CommandTransfer commandTransfer;
    private PureRobot robot;

    public SimpleRobotApi() {
        commandTransfer = new SimpleCommandTransfer();
        robotState = new RobotState(0, 0, 0, CleaningDevice.WATER);
        robot = new PureRobot();
    }

    public void executeCommands(List<String> commands) {
        robotState = robot.executeCommands((s) -> commandTransfer.transfer(s), commands, robotState);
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
