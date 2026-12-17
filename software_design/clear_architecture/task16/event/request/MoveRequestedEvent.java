package clear_architecture.task16.event.request;

public record MoveRequestedEvent(int meters) implements RequestEvent {
}
