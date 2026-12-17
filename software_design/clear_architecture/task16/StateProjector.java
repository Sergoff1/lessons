package clear_architecture.task16;

import clear_architecture.task16.event.Event;
import clear_architecture.task16.event.response.DeviceSetEvent;
import clear_architecture.task16.event.response.MovedEvent;
import clear_architecture.task16.event.response.ResponseEvent;
import clear_architecture.task16.event.response.StartEvent;
import clear_architecture.task16.event.response.StopEvent;
import clear_architecture.task16.event.response.TurnedEvent;
import clear_architecture.task16.model.RobotState;

import java.util.List;

public class StateProjector {

    private final RobotState initialState;

    public StateProjector(RobotState initialState) {
        this.initialState = initialState;
    }

    public RobotState projectState(List<? extends ResponseEvent> events) {
        RobotState currentState = initialState;
        for (Event event : events) {
            currentState = switch (event) {
                case MovedEvent m -> new RobotState(m.x(), m.y(), currentState.angle(), currentState.cleaningDevice());
                case TurnedEvent t -> new RobotState(currentState.x(), currentState.y(), t.angle(), currentState.cleaningDevice());
                case DeviceSetEvent d -> new RobotState(currentState.x(), currentState.y(), currentState.angle(), d.cleaningDevice());
                case StartEvent s -> currentState;
                case StopEvent s -> currentState;
                default -> currentState;
            };
        }

        return currentState;
    }

}
