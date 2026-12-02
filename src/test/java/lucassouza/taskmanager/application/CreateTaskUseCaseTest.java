package lucassouza.taskmanager.application;

import lucassouza.taskmanager.application.input.CreateTaskInput;
import lucassouza.taskmanager.application.output.TaskOutPut;
import lucassouza.taskmanager.domain.Task;
import lucassouza.taskmanager.domain.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private CreateTaskUseCase useCase;

    @Test
    void should_create_task_successfully() {

        // Given
        var input = new CreateTaskInput(
                "Estudar java",
                Optional.of("Finalizar o módulo de Record")
        );

        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        TaskOutPut output = useCase.execute(input);

        // Then
        assertNotNull(output);
        assertNotNull(output.id());
        assertEquals("Estudar java", output.title());
        assertEquals(Optional.of("Finalizar o módulo de Record"), output.description());
        assertEquals("PENDING", output.status());
    }

    @Test
    void should_save_task_with_input_data() {

        // Given
        var input = new CreateTaskInput("Estudar java", Optional.empty());

        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        useCase.execute(input);

        // Then
        var captor = ArgumentCaptor.forClass(Task.class);
        verify(repository, times(1)).save(captor.capture());

        Task saved = captor.getValue();
        assertEquals("Estudar java", saved.getTitle());
        assertEquals(Optional.empty(), saved.getDescription());
    }
}