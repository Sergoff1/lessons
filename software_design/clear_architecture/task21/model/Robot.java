package clear_architecture.task21.model;

import java.awt.geom.Point2D;
import java.util.List;

public interface Robot {

    Robot executeCommands(List<String> commands);

    Point2D getPosition();

    int getAngle();

    CleaningDevice getDevice();
}
