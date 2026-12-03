package lucassouza.taskmanager.infrastructure.reposiroty.reposnse;

import com.fasterxml.jackson.annotation.JsonInclude;
import lucassouza.taskmanager.application.output.TaskOutPut;

@JsonInclude(JsonInclude.Include.NON_ABSENT)
public record TaskResponse(String id, String title, String description, String status){
    public static TaskResponse from(TaskOutPut outPut){
        return new TaskResponse(outPut.id(),
                outPut.title(),
                outPut.description().orElse(null),
                outPut.status());
    }

}
