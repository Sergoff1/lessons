package clear_architecture.task1;

import java.awt.geom.Point2D;
import java.util.List;


record Command(String name, String value) {}

public class Robot {

    private CleaningDevice currentDevice;
    private double currentAngle;
    private Point2D currentPosition;

    public Robot() {
        currentPosition = new Point2D.Double(0, 0);
        currentAngle = 0;
        currentDevice = CleaningDevice.WATER;
    }

    public void move(int meters) {
        //Можно добавить валидацию входных значений, но пока я этого делать не буду
        double newX = currentPosition.getX() + meters * Math.cos(Math.toRadians(currentAngle));
        double newY = currentPosition.getY() + meters * Math.sin(Math.toRadians(currentAngle));
        currentPosition.setLocation(newX, newY);
        System.out.printf("POS %f, %f \n", newX, newY);
    }

    public void turn(double degrees) {
        currentAngle += degrees;
        System.out.println("ANGLE " + currentAngle);
    }

    public void set(CleaningDevice device) {
        currentDevice = device;
        System.out.println("STATE " + currentDevice.toString().toLowerCase());
    }

    public void start() {
        System.out.println("START WITH " + currentDevice.toString().toLowerCase());
    }

    public void stop() {
        System.out.println("STOP");
    }

    public enum CleaningDevice {
        WATER, SOAP, BRUSH
    }

    public void executeCommands(List<Command> commands) {
        for (Command command : commands) {
            switch (command.name()) {
                case "move" -> move(Integer.parseInt(command.value()));
                case "turn" -> turn(Double.parseDouble(command.value()));
                case "set" -> set(CleaningDevice.valueOf(command.value().toUpperCase()));
                case "start" -> start();
                case "stop" -> stop();
                default -> System.out.println("Unknown command " + command);
            }
        }
    }

    public static void main(String[] args) {
        List<Command> commands = List.of(
                new Command("set", "brush"),
                new Command("start", ""),
                new Command("move", "5"),
                new Command("turn", "60"),
                new Command("move", "10"),
                new Command("turn", "-60"),
                new Command("move", "5"),
                new Command("stop", ""));

        Robot robot = new Robot();
        robot.executeCommands(commands);
    }
}
