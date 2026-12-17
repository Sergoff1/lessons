package clear_architecture.task16;

import clear_architecture.task16.command.CommandHandler;
import clear_architecture.task16.command.MoveCommand;
import clear_architecture.task16.command.SetCommand;
import clear_architecture.task16.command.StartCommand;
import clear_architecture.task16.command.StopCommand;
import clear_architecture.task16.command.TurnCommand;
import clear_architecture.task16.model.CleaningDevice;
import clear_architecture.task16.model.RobotState;
import clear_architecture.task16.procesor.MoveProcessor;
import clear_architecture.task16.procesor.SetDeviceProcessor;
import clear_architecture.task16.procesor.StartProcessor;
import clear_architecture.task16.procesor.StopProcessor;
import clear_architecture.task16.procesor.TurnProcessor;

public class Client {

    public static void main(String[] args) {
        EventStore eventStore = new EventStore();
        StateProjector stateProjector = new StateProjector(new RobotState(0, 0, 0, CleaningDevice.WATER));
        MoveProcessor moveProcessor = new MoveProcessor(eventStore, stateProjector);
        TurnProcessor turnProcessor = new TurnProcessor(eventStore, stateProjector);
        SetDeviceProcessor setDeviceProcessor = new SetDeviceProcessor(eventStore, stateProjector);
        StartProcessor startProcessor = new StartProcessor(eventStore);
        StopProcessor stopProcessor = new StopProcessor(eventStore);

        Long robotId = 1L;

        CommandHandler commandHandler = new CommandHandler(eventStore);

        commandHandler.handleCommand(robotId, new MoveCommand(100));
        commandHandler.handleCommand(robotId, new TurnCommand(-90));
        commandHandler.handleCommand(robotId, new SetCommand(CleaningDevice.SOAP));
        commandHandler.handleCommand(robotId, new StartCommand());
        commandHandler.handleCommand(robotId, new MoveCommand(50));
        commandHandler.handleCommand(robotId, new StopCommand());

        System.out.println(eventStore.getEvents(robotId));
    }
}
