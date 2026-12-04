package lucassouza.taskmanager.infrastructure.http.request;

import lucassouza.taskmanager.application.UpdateTaskUseCase;
import lucassouza.taskmanager.application.input.UpdateTaskInput;
import lucassouza.taskmanager.domain.TaskStatus;

import java.util.Optional;

public record UpdateCreateTaskRequest(
        Optional<String> title,
        Optional<String> description,
        Optional<String> status
) {
    public UpdateTaskInput toInput(){
        return new UpdateTaskInput(title, description, status);
    }
}
