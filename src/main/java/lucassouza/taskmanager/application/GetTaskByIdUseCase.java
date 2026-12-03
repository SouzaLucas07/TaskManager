package lucassouza.taskmanager.application;

import lucassouza.taskmanager.application.output.TaskOutPut;
import lucassouza.taskmanager.domain.TaskId;
import lucassouza.taskmanager.domain.TaskNotFoundException;
import lucassouza.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class GetTaskByIdUseCase {
    private final TaskRepository repository;

    public GetTaskByIdUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskOutPut execute(TaskId id){
        return repository.findById(id).map(TaskOutPut::from).orElseThrow();
    }

}
