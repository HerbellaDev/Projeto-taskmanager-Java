package dio.taskmanager.infrastructure.repository.http;


import dio.taskmanager.application.CreateTaskUseCase;
import dio.taskmanager.application.DeleteTaskUseCase;
import dio.taskmanager.application.GetTaskByIdUseCase;
import dio.taskmanager.application.GetTaskUseCase;
import dio.taskmanager.application.UpdateTaskUseCase;
import dio.taskmanager.application.input.CreateTaskInput;
import dio.taskmanager.domain.Task;
import dio.taskmanager.domain.TaskId;
import dio.taskmanager.domain.TaskRepository;
import dio.taskmanager.infrastructure.repository.http.request.CreateTaskRequest;
import dio.taskmanager.infrastructure.repository.http.request.UpdateTaskRequest;
import dio.taskmanager.infrastructure.repository.http.response.TaskResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Controlador REST responsável por expor os endpoints de gerenciamento de tarefas.
 * Mapeado sob o caminho base {@code /tasks}.
 */
@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final GetTaskUseCase getTaskUseCase;
    private final GetTaskByIdUseCase getTaskByIdUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;

    /**
     * Cria uma nova instância do controlador com os casos de uso necessários.
     *
     * @param createTaskUseCase caso de uso para criação de tarefas
     * @param getTaskUseCase caso de uso para listagem de tarefas
     * @param getTaskByIdUseCase caso de uso para busca de tarefa por ID
     * @param deleteTaskUseCase caso de uso para remoção de tarefas
     * @param updateTaskUseCase caso de uso para atualização parcial de tarefas
     */
    public TaskController(CreateTaskUseCase createTaskUseCase, GetTaskUseCase getTaskUseCase, GetTaskByIdUseCase getTaskByIdUseCase, DeleteTaskUseCase deleteTaskUseCase, UpdateTaskUseCase updateTaskUseCase){
        this.createTaskUseCase = createTaskUseCase;
        this.getTaskUseCase = getTaskUseCase;
        this.getTaskByIdUseCase = getTaskByIdUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
        this.updateTaskUseCase = updateTaskUseCase;
    }

    /**
     * Cria uma nova tarefa.
     *
     * @param request dados da tarefa a ser criada
     * @return a tarefa criada com status {@code 201 Created}
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    TaskResponse create(@RequestBody @Valid CreateTaskRequest request){
        var input = request.toInput();
        var output = createTaskUseCase.execute(input);
        return TaskResponse.from(output);
    }

    /**
     * Lista todas as tarefas cadastradas.
     *
     * @return lista de tarefas
     */
    @GetMapping
    List<TaskResponse> list(){
        return getTaskUseCase.execute().stream().map(TaskResponse::from).toList();
    }

    /**
     * Busca uma tarefa específica pelo seu identificador.
     *
     * @param id UUID da tarefa
     * @return dados da tarefa encontrada
     */
    @GetMapping("/{id}")
    TaskResponse read(@PathVariable UUID id){
        var output = getTaskByIdUseCase.execute(new TaskId(id));
        return TaskResponse.from(output);
    }

    /**
     * Remove uma tarefa pelo seu identificador.
     *
     * @param id UUID da tarefa a ser removida
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable UUID id){
        deleteTaskUseCase.execute(new TaskId(id));
    }

    /**
     * Atualiza parcialmente os dados de uma tarefa existente.
     *
     * @param id UUID da tarefa
     * @param request campos a serem atualizados
     * @return tarefa atualizada
     */
    @PatchMapping("/{id}")
    TaskResponse update(@PathVariable UUID id, @RequestBody UpdateTaskRequest request){
        var input = request.toInput();
        var output = updateTaskUseCase.execute(new TaskId(id), input);
        return TaskResponse.from(output);

    }

}
