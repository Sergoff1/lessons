package clear_architecture.task19.response;

import clear_architecture.task19.model.RobotState;

public record Result<T>(T response, RobotState robotState) {
}
