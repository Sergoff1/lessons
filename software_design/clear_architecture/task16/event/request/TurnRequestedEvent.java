package clear_architecture.task16.event.request;

public record TurnRequestedEvent(double angle) implements RequestEvent {
}
