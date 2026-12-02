/*package lucassouza.taskmanager.domain;

import org.springframework.util.Assert;

import java.util.UUID;

public record TaskId(UUID id) {
    public TaskId{
        Assert.notNull(id, "id must not be null");
    }
    public TaskId(){
        this(UUID.randomUUID());
    }

}
 */
package lucassouza.taskmanager.domain;

import org.springframework.util.Assert;

import java.util.UUID;

public record TaskId(UUID id) {

    public TaskId {
        Assert.notNull(id, "id must not be null");
    }

    public TaskId() {
        this(UUID.randomUUID());
    }

    public static TaskId from(String value) {
        return new TaskId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return id.toString();
    }
}