package dio.taskmanager.domain;

import ch.qos.logback.core.status.Status;
import jdk.jshell.Snippet;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

import java.util.Optional;

/**
 * Entidade de domínio que representa uma tarefa no sistema.
 */
@Getter
@Setter
public class Task {
    private TaskId id;
    private String title;
    private Optional <String> description;
    private TaskStatus status;

    /**
     * Cria uma nova tarefa com ID gerado automaticamente e status inicial {@link TaskStatus#PENDING}.
     *
     * @param title título obrigatório da tarefa
     * @param description descrição opcional da tarefa
     */
    public Task(String title, Optional <String> description){
        Assert.notNull(title, "Title must be not null");

        this.id = new TaskId();
        this.title = title;
        this.description = description;
        this.status = TaskStatus.PENDING;
    }

    /**
     * Atualiza parcialmente os atributos da tarefa com os valores presentes.
     *
     * @param title novo título, se informado
     * @param description nova descrição, se informada
     * @param status novo status, se informado
     */
    public void update(Optional<String> title, Optional<String> description, Optional<TaskStatus> status) {
        title.ifPresent(this::setTitle);
        description.ifPresent(d -> this.setDescription(Optional.of(d)));
        status.ifPresent(this::setStatus);
    }

}

