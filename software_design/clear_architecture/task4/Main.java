package clear_architecture.task4;

import java.util.List;
import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) {
        List<Command> commands = List.of(
                new Command("set", "brush"),
                new Command("start", ""),
                new Command("move", "5"),
                new Command("turn", "60"),
                new Command("move", "10"),
                new Command("turn", "-60"),
                new Command("move", "5"),
                new Command("stop", ""));

        Consumer<String> transferToRobot = System.out::println;
        Cleaner cleaner = new Cleaner(transferToRobot);

        cleaner.processCommands(commands);
    }
}
