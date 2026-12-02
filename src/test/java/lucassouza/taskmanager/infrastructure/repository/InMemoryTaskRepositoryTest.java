package lucassouza.taskmanager.infrastructure.repository;

import lucassouza.taskmanager.domain.*;

class InMemoryTaskRepositoryTest extends TaskRepositoryTest {

    private InMemoryTaskRepository repository;

    @Override
    protected TaskRepository creatRepositiry() {
        return new InMemoryTaskRepository();
    }
}