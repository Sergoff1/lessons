package clear_architecture.task16.procesor;

import clear_architecture.task16.EventStore;
import clear_architecture.task16.event.request.RequestEvent;
import clear_architecture.task16.event.request.StopRequestedEvent;
import clear_architecture.task16.event.response.StopEvent;

public class StopProcessor implements Processor {

    private final EventStore eventStore;

    public StopProcessor(EventStore eventStore) {
        this.eventStore = eventStore;
        eventStore.subscribe(StopRequestedEvent.class, this);
    }

    @Override
    public void process(long robotId, RequestEvent event) {
        if (!(event instanceof StopRequestedEvent)) {
            return;
        }

        StopEvent stopEvent = new StopEvent();

        eventStore.addEvent(robotId, stopEvent);
    }
}
