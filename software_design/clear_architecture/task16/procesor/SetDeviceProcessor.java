package clear_architecture.task16.procesor;

import clear_architecture.task16.EventStore;
import clear_architecture.task16.StateProjector;
import clear_architecture.task16.event.request.RequestEvent;
import clear_architecture.task16.event.request.SetDeviceRequestedEvent;
import clear_architecture.task16.event.response.DeviceSetEvent;
import clear_architecture.task16.event.response.ResponseEvent;
import clear_architecture.task16.model.RobotState;

import java.util.List;

public class SetDeviceProcessor implements Processor {

    private final EventStore eventStore;
    private final StateProjector stateProjector;

    public SetDeviceProcessor(EventStore eventStore, StateProjector stateProjector) {
        this.eventStore = eventStore;
        this.stateProjector = stateProjector;
        eventStore.subscribe(SetDeviceRequestedEvent.class, this);
    }

    @Override
    public void process(long robotId, RequestEvent event) {
        if (!(event instanceof SetDeviceRequestedEvent setEvent)) {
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
                currentState.angle(),
                setEvent.cleaningDevice());

        DeviceSetEvent deviceSetEvent = new DeviceSetEvent(newState.cleaningDevice());

        eventStore.addEvent(robotId, deviceSetEvent);
    }

}
