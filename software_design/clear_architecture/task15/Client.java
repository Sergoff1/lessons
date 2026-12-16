package clear_architecture.task15;

import clear_architecture.task15.command.Command;
import clear_architecture.task15.command.CommandHandler;
import clear_architecture.task15.command.MoveCommand;
import clear_architecture.task15.command.SetCommand;
import clear_architecture.task15.command.StartCommand;
import clear_architecture.task15.command.StopCommand;
import clear_architecture.task15.command.TurnCommand;
import clear_architecture.task15.model.CleaningDevice;

import java.util.List;

public class Client {

    public static void main(String[] args) {
        EventStore eventStore = new EventStore();

        CommandHandler commandHandler = new CommandHandler(eventStore);

        commandHandler.handleCommand(new MoveCommand(100));
        commandHandler.handleCommand(new TurnCommand(-90));
        commandHandler.handleCommand(new SetCommand(CleaningDevice.SOAP));
        commandHandler.handleCommand(new StartCommand());
        commandHandler.handleCommand(new MoveCommand(50));
        commandHandler.handleCommand(new StopCommand());

        System.out.println("Current robot state " + eventStore.getCurrentState());

        List<String> eventsLog = eventStore.getEvents().stream().map(Command::log).toList();

        System.out.println("Events log: " + eventsLog);
    }
}
