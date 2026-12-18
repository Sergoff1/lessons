package clear_architecture.task17.result;

public enum SetDeviceResponse {

    OK("STATE_OK"),
    NO_WATER("OUT_OF_WATER"),
    NO_SOAP("OUT_OF_SOAP");

    private final String value;

    SetDeviceResponse(String value) {
        this.value = value;
    }
}
