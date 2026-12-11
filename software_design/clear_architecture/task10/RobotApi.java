package clear_architecture.task10;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public class RobotApi {

    public RobotState move(TriFunction<Consumer<String>, Integer, RobotState, RobotState> function,
                           Consumer<String> transfer,
                           Integer meters,
                           RobotState state) {
        return function.apply(transfer, meters, state);
    }

    public RobotState turn(TriFunction<Consumer<String>, Double, RobotState, RobotState> function,
                           Consumer<String> transfer,
                           Double degrees,
                           RobotState state) {
        return function.apply(transfer, degrees, state);
    }

    public RobotState set(TriFunction<Consumer<String>, CleaningDevice, RobotState, RobotState> function,
                          Consumer<String> transfer,
                          CleaningDevice cleaningDevice,
                          RobotState state) {
        return function.apply(transfer, cleaningDevice, state);
    }

    public RobotState start(BiFunction<Consumer<String>, RobotState, RobotState> function,
                            Consumer<String> transfer,
                            RobotState state) {
        return function.apply(transfer, state);
    }

    public RobotState stop(BiFunction<Consumer<String>, RobotState, RobotState> function,
                           Consumer<String> transfer,
                           RobotState state) {
        return function.apply(transfer, state);
    }

    public RobotState executeCommands(TriFunction<Consumer<String>, List<String>, RobotState, RobotState> function,
                                      Consumer<String> transfer,
                                      List<String> commands,
                                      RobotState state) {
        return function.apply(transfer, commands, state);
    }

}
