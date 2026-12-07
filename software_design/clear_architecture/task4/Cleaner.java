package clear_architecture.task4;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.function.Consumer;

public class Cleaner {

    private CleaningDevice currentDevice;
    private double currentAngle;
    private final Point2D currentPosition;
    private final Consumer<String> transfer;

    public Cleaner(Consumer<String> transfer) {
        currentPosition = new Point2D.Double(0, 0);
        currentAngle = 0;
        currentDevice = CleaningDevice.WATER;
        this.transfer = transfer;
    }

    private void transferToCleaner(String command) {
        transfer.accept(command);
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

    public void processCommands(List<Command> commands) {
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
}
