package clear_architecture.task16.procesor;

import clear_architecture.task16.EventStore;
import clear_architecture.task16.StateProjector;
import clear_architecture.task16.event.request.RequestEvent;
import clear_architecture.task16.event.request.TurnRequestedEvent;
import clear_architecture.task16.event.response.ResponseEvent;
import clear_architecture.task16.event.response.TurnedEvent;
import clear_architecture.task16.model.RobotState;

import java.util.List;

public class TurnProcessor implements Processor {

    private final EventStore eventStore;
    private final StateProjector stateProjector;

    public TurnProcessor(EventStore eventStore, StateProjector stateProjector) {
        this.eventStore = eventStore;
        this.stateProjector = stateProjector;
        eventStore.subscribe(TurnRequestedEvent.class, this);
    }

    @Override
    public void process(long robotId, RequestEvent event) {
        if (!(event instanceof TurnRequestedEvent requestedEvent)) {
            return;
        }

        List<ResponseEvent> responseEvents = eventStore.getEvents(robotId).stream()
                .filter(e -> e instanceof ResponseEvent)
                .map(e -> (ResponseEvent) e)
                .toList();

        RobotState currentState = stateProjector.projectState(responseEvents);

        RobotState newState = new RobotState(
                currentState.x(),
                currentState.y(),
                currentState.angle() + requestedEvent.angle(),
                currentState.cleaningDevice());

        TurnedEvent turnedEvent = new TurnedEvent(newState.angle());

        eventStore.addEvent(robotId, turnedEvent);
    }
}
