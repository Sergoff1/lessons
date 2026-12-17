package clear_architecture.task16.procesor;

import clear_architecture.task16.event.request.RequestEvent;

public interface Processor {

    void process(long robotId, RequestEvent event);
}
