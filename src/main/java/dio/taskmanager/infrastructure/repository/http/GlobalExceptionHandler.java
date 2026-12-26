package dio.taskmanager.infrastructure.repository.http;

import dio.taskmanager.domain.TaskNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Tratador global de exceções para os controladores REST da aplicação.
 * Converte exceções de domínio e de validação em respostas HTTP adequadas.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * Trata exceções quando uma tarefa não é encontrada.
     *
     * @param ex exceção lançada
     * @return mensagem de erro com status {@code 404 Not Found}
     */
    @ExceptionHandler(TaskNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleTaskNotFoundException(TaskNotFoundException ex) {
        return ex.getMessage();
    }

    /**
     * Trata erros de validação nos corpos das requisições.
     *
     * @param ex exceção contendo os campos inválidos
     * @return mapa de campo para mensagem de erro com status {@code 400 Bad Request}
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName =((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return errors;
    }

}
