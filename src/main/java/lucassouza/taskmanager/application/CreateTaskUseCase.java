/*package lucassouza.taskmanager.application;

import lucassouza.taskmanager.application.input.CreateTaskInput;
import lucassouza.taskmanager.application.output.TaskOutPut;
import lucassouza.taskmanager.domain.Task;
import lucassouza.taskmanager.domain.TaskRepository;

public class CreateTaskUseCase {
    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskOutPut execute(CreateTaskInput input){
       var task = new Task(input.title(), input.description());
       var saved = repository.save(task);
        return TaskOutPut.from(task);
    }
}
*/
package lucassouza.taskmanager.application;

import lucassouza.taskmanager.application.input.CreateTaskInput;
import lucassouza.taskmanager.application.output.TaskOutPut;
import lucassouza.taskmanager.domain.Task;
import lucassouza.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {

    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutPut execute(CreateTaskInput input) {
        var task = new Task(input.title(), input.description());
        var saved = repository.save(task);
        return TaskOutPut.from(saved);
    }
}