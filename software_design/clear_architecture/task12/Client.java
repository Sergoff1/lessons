package clear_architecture.task12;

public class Client {

    public static void main(String[] args) {
        RobotApi robotApi = new RobotApi();
        String commandStream = "100 move -90 turn soap set start 50 move stop";

        robotApi.make(commandStream);
    }
}
