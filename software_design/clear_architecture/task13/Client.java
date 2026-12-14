package clear_architecture.task13;

public class Client {

    public static void main(String[] args) {
        RobotApi robotApi = new RobotApi();
        RobotState initialState = new RobotState(0, 0, 0, CleaningDevice.WATER);

        robotApi.move(100)
                .bind((i) -> robotApi.turn(-90))
                .bind((i) -> robotApi.set(CleaningDevice.SOAP))
                .bind((i) -> robotApi.start())
                .bind((i) -> robotApi.move(50))
                .bind((i) -> robotApi.stop())
                .run(initialState);

    }
}
