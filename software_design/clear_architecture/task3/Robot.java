package clear_architecture.task3;

import java.awt.geom.Point2D;
import java.util.List;

record Command(String name, String value) {}

enum CleaningDevice {
    WATER, SOAP, BRUSH
}

interface Cleaner {
    void executeCommand(String command);
}

class SimpleCleaner implements Cleaner {

    @Override
    public void executeCommand(String command) {
        System.out.println(command);
    }
}

public class Robot {

    private CleaningDevice currentDevice;
    private double currentAngle;
    private final Point2D currentPosition;
    private final Cleaner cleaner;

    public Robot(Cleaner cleaner) {
        currentPosition = new Point2D.Double(0, 0);
        currentAngle = 0;
        currentDevice = CleaningDevice.WATER;
        this.cleaner = cleaner;
    }

    private void transferToCleaner(String command) {
        cleaner.executeCommand(command);
    }

    private void move(int meters) {
        //Можно добавить валидацию входных значений, но пока я этого делать не буду
        double newX = currentPosition.getX() + meters * Math.cos(Math.toRadians(currentAngle));
        double newY = currentPosition.getY() + meters * Math.sin(Math.toRadians(currentAngle));
        currentPosition.setLocation(newX, newY);
        transferToCleaner(String.format("POS %f, %f", newX, newY));
    }

    private void turn(double degrees) {
        currentAngle += degrees;
        transferToCleaner("ANGLE " + currentAngle);
    }

    private void set(CleaningDevice device) {
        currentDevice = device;
        transferToCleaner("STATE " + currentDevice.toString().toLowerCase());
    }

    private void start() {
        transferToCleaner("START WITH " + currentDevice.toString().toLowerCase());
    }

    private void stop() {
        transferToCleaner("STOP");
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

        Cleaner cleaner = new SimpleCleaner();
        Robot robot = new Robot(cleaner);
        robot.executeCommands(commands);
    }
}
