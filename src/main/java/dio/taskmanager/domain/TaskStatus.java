package dio.taskmanager.domain;

public enum TaskStatus {
    PENDING,
    IN_PROGRESS,
    COMPLETED;

    public void ifPresent(Object setStatus) {

    }
}
