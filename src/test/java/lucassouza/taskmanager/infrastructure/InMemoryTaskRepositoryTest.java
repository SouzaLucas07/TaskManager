package lucassouza.taskmanager.infrastructure;

import lucassouza.taskmanager.domain.*;
import lucassouza.taskmanager.infrastructure.reposiroty.InMemoryTaskRepository;

class InMemoryTaskRepositoryTest extends TaskRepositoryTest {

    private InMemoryTaskRepository repository;

    @Override
    protected TaskRepository creatRepositiry() {
        return new InMemoryTaskRepository();
    }
}