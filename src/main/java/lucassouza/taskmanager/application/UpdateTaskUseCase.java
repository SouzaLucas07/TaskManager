package lucassouza.taskmanager.application;

import lucassouza.taskmanager.application.input.UpdateTaskInput;
import lucassouza.taskmanager.application.output.TaskOutPut;
import lucassouza.taskmanager.domain.TaskId;
import lucassouza.taskmanager.domain.TaskNotFoundException;
import lucassouza.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateTaskUseCase {
    private final TaskRepository repository;

    public UpdateTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskOutPut execute(TaskId id, UpdateTaskInput input) {
        var task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        task.update(input.title(), input.description(), input.status());
        var update = repository.save(task);
        return TaskOutPut.from(update);
    }
}
