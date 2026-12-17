package clear_architecture.task16.event.request;

import clear_architecture.task16.model.CleaningDevice;

public record SetDeviceRequestedEvent(CleaningDevice cleaningDevice) implements RequestEvent {
}
