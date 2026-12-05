package clear_architecture.task2;

import java.awt.geom.Point2D;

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

    public static void main(String[] args) {
        Robot robot = new Robot();

        robot.set(CleaningDevice.BRUSH);
        robot.start();
        robot.move(5);
        robot.turn(60);
        robot.move(10);
        robot.turn(-60);
        robot.move(5);
        robot.stop();
    }
}

