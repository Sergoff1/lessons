package clear_architecture.task16.procesor;

import clear_architecture.task16.EventStore;
import clear_architecture.task16.event.request.RequestEvent;
import clear_architecture.task16.event.request.StartRequestedEvent;
import clear_architecture.task16.event.response.StartEvent;

public class StartProcessor implements Processor {

    private final EventStore eventStore;

    public StartProcessor(EventStore eventStore) {
        this.eventStore = eventStore;
        eventStore.subscribe(StartRequestedEvent.class, this);
    }

    @Override
    public void process(long robotId, RequestEvent event) {
        if (!(event instanceof StartRequestedEvent)) {
            return;
        }

        StartEvent startEvent = new StartEvent();

        eventStore.addEvent(robotId, startEvent);
    }
}
