package lucassouza.taskmanager.infrastructure.repository;

import lucassouza.taskmanager.domain.Task;
import lucassouza.taskmanager.domain.TaskId;
import lucassouza.taskmanager.domain.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class InMemoryTaskRepositoryTest {

    private InMemoryTaskRepository repository;

    @BeforeEach
    void setup() {
        repository = new InMemoryTaskRepository();
    }

    @Test
    void should_save_and_retrieve_task_by_id() {

        // Given
        var task = new Task("Passar na padaria", Optional.empty());

        // When
        var saved = repository.save(task);
        Optional<Task> result = repository.findById(saved.getId());

        // Then
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(task.getId());
        assertThat(result.get().getDescription()).isEqualTo(task.getDescription());
        assertThat(result.get().getStatus()).isEqualTo(task.getStatus());
    }

    @Test
    void should_find_all_persisted_tasks() {

        // Given
        var task1 = new Task("Arrumar chuveiro", Optional.of("Comprar chuveiro novo"));
        var task2 = new Task("Trocar interruptor", Optional.of("Encontrar chave de fenda"));

        repository.save(task1);
        repository.save(task2);

        // When
        List<Task> tasks = repository.findAll();

        // Then
        assertThat(tasks).hasSize(2);
        assertThat(tasks)
                .extracting(Task::getId)
                .containsExactlyInAnyOrder(task1.getId(), task2.getId());
    }

    @Test
    void should_delete_task_by_id() {

        // Given
        var task = repository.save(new Task("Treinar na academia", Optional.empty()));
        var taskId = task.getId();

        // When
        repository.delete(taskId);
        Optional<Task> result = repository.findById(taskId);

        // Then
        assertThat(result).isEmpty();
    }

    @Test
    void should_return_empty_when_searching_non_existent_task() {

        // Given
        var nonExistentId = new TaskId();

        // When
        Optional<Task> result = repository.findById(nonExistentId);

        // Then
        assertThat(result).isEmpty();
    }

    @Test
    void should_update_task_status_successfully() {

        // Given
        var task = repository.save(
                new Task("Atualizar carteira de habilitação", Optional.empty())
        );

        task.setDescription(Optional.of("Não expirou ainda"));
        task.setStatus(TaskStatus.IN_PROGRESS);

        // When
        repository.save(task);
        Optional<Task> result = repository.findById(task.getId());

        // Then
        assertThat(result).isPresent();
        assertThat(result.get().getDescription()).isEqualTo(Optional.of("Não expirou ainda"));
        assertThat(result.get().getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
    }
}