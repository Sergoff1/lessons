package clear_architecture.task9;

public class SimpleCommandTransfer implements CommandTransfer {

    @Override
    public void transfer(String command) {
        System.out.println(command);
    }
}
