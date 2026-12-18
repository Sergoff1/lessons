package clear_architecture.task17.result;

public enum MoveResponse {

    OK("MOVE_OK"),
    BARRIER("HIT_BARRIER");

    private final String value;

    MoveResponse(String value) {
        this.value = value;
    }
}
