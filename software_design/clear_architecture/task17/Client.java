package clear_architecture.task17;

import clear_architecture.task17.model.CleaningDevice;
import clear_architecture.task17.model.RobotState;
import clear_architecture.task17.result.Result;

import java.util.ArrayList;
import java.util.List;

import static clear_architecture.task17.RobotApi.move;
import static clear_architecture.task17.RobotApi.set;
import static clear_architecture.task17.RobotApi.start;
import static clear_architecture.task17.RobotApi.stop;
import static clear_architecture.task17.RobotApi.turn;

public class Client {

    public static void main(String[] args) {
        StateMonad<RobotState, List<String>> initialState = new StateMonad<>(
                new RobotState(0, 0, 0, CleaningDevice.WATER), new ArrayList<>());

        Result<RobotState, List<String>> result = initialState
                .bind(move(100))
                .bind(turn(-90))
                .bind(set(CleaningDevice.SOAP))
                .bind(start())
                .bind(move(50))
                .bind(stop())
                .unwrap();

        System.out.println("Final state: " + result.state());
        System.out.println("Log: " + result.log());
    }
}
