package clear_architecture.task16;

import clear_architecture.task16.event.Event;
import clear_architecture.task16.event.request.RequestEvent;
import clear_architecture.task16.procesor.Processor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EventStore {

    private final Map<Long, List<Event>> events;
    private final Map<Class<? extends RequestEvent>, List<Processor>> subscribers;

    public EventStore() {
        events = new ConcurrentHashMap<>();
        subscribers = new ConcurrentHashMap<>();
    }

    public void addEvent(Long robotId, Event event) {
        events.computeIfAbsent(robotId, k -> new ArrayList<>()).add(event);
        if (event instanceof RequestEvent requestEvent) {
            notify(robotId, requestEvent);
        }
    }

    public void addEvents(Long robotId, List<Event> eventList) {
        events.computeIfAbsent(robotId, k -> new ArrayList<>()).addAll(eventList);
        for (Event event : eventList) {
            if (event instanceof RequestEvent requestEvent) {
                notify(robotId, requestEvent);
            }
        }
    }

    public List<Event> getEvents(Long robotId) {
        return new ArrayList<>(events.get(robotId));
    }

    public void subscribe(Class<? extends RequestEvent> eventType, Processor processor) {
        subscribers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(processor);
    }

    private void notify(long robotId, RequestEvent event) {
        List<Processor> processors = subscribers.get(event.getClass());

        for (Processor processor : processors) {
            processor.process(robotId, event);
        }
    }
}
