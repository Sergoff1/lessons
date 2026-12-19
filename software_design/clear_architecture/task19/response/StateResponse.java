package clear_architecture.task19.response;

import clear_architecture.task19.model.CleaningDevice;

public record StateResponse(CleaningDevice cleaningDevice, boolean success) implements Response {
}
