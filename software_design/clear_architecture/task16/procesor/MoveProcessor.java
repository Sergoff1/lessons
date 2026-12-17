package clear_architecture.task16.procesor;

import clear_architecture.task16.EventStore;
import clear_architecture.task16.StateProjector;
import clear_architecture.task16.event.request.MoveRequestedEvent;
import clear_architecture.task16.event.request.RequestEvent;
import clear_architecture.task16.event.response.MovedEvent;
import clear_architecture.task16.event.response.ResponseEvent;
import clear_architecture.task16.model.RobotState;

import java.util.List;

public class MoveProcessor implements Processor {

    private final EventStore eventStore;
    private final StateProjector stateProjector;

    public MoveProcessor(EventStore eventStore, StateProjector stateProjector) {
        this.eventStore = eventStore;
        this.stateProjector = stateProjector;
        eventStore.subscribe(MoveRequestedEvent.class, this);
    }

    @Override
    public void process(long robotId, RequestEvent event) {
        if (!(event instanceof MoveRequestedEvent requestedEvent)) {
            return;
        }

        List<ResponseEvent> responseEvents = eventStore.getEvents(robotId).stream()
                .filter(e -> e instanceof ResponseEvent)
                .map(e -> (ResponseEvent) e)
                .toList();

        RobotState currentState = stateProjector.projectState(responseEvents);

        RobotState newState = new RobotState(
                currentState.x() + requestedEvent.meters() * Math.cos(Math.toRadians(currentState.angle())),
                currentState.y() + requestedEvent.meters() * Math.sin(Math.toRadians(currentState.angle())),
                currentState.angle(),
                currentState.cleaningDevice());

        MovedEvent movedEvent = new MovedEvent(newState.x(), newState.y());

        eventStore.addEvent(robotId, movedEvent);
    }
}
