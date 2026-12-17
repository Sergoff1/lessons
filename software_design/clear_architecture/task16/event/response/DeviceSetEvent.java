package clear_architecture.task16.event.response;

import clear_architecture.task16.model.CleaningDevice;

public record DeviceSetEvent(CleaningDevice cleaningDevice) implements ResponseEvent {
}
