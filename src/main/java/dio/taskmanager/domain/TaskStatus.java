package dio.taskmanager.domain;

/**
 * Representa os possíveis estados do ciclo de vida de uma tarefa.
 */
public enum TaskStatus {
    /** Tarefa criada e aguardando início. */
    PENDING,
    /** Tarefa atualmente em execução. */
    IN_PROGRESS,
    /** Tarefa finalizada. */
    COMPLETED;

    public void ifPresent(Object setStatus) {

    }
}
