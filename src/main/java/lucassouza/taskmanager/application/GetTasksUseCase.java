package lucassouza.taskmanager.application;
import lucassouza.taskmanager.application.input.CreateTaskInput;
import lucassouza.taskmanager.application.output.TaskOutPut;
import lucassouza.taskmanager.domain.Task;
import lucassouza.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetTasksUseCase {
    private final TaskRepository repository;

    public GetTasksUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public List<TaskOutPut> execute(){
        return repository.findAll().stream().map(TaskOutPut::from).toList();
    }
}
