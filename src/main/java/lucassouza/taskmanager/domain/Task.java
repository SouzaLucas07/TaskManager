package lucassouza.taskmanager.domain;

import org.springframework.util.Assert;

import java.util.Optional;

public class Task {
    private String id;
    private String title;
    private Optional<String> description;
    private TaskStatus status;

    public Task( String title, Optional<String> description, TaskStatus status) {
        Assert.notNull(title, "title must not null");
        this.id = String.valueOf(new TaskId());
        this.title = title;
        this.description = description;
        this.status = TaskStatus.PENDING;
    }
}
