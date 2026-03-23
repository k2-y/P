package org.example.endpoints.tasks;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.dto.tasks.TaskRequest;
import org.example.dto.tasks.TaskResponse;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


@Tag(name = "Tasks", description = "API для управления задачами")
@RequestMapping(value = "/api/v1/tasks", produces = APPLICATION_JSON_VALUE)
public interface TaskApi {

    @Operation(summary = "Создать задачу")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    @ApiResponse(responseCode = "201", description = "Задача успешно выполнена")
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    ResponseEntity<EntityModel<TaskResponse>> createTask(@Valid @RequestBody TaskRequest taskRequest);

    @Operation(summary = "Получить все задачи")
    @ApiResponse(responseCode = "200", description = "Задачи успешно получены")
    @GetMapping
    PagedModel<EntityModel<TaskResponse>> getAllTasks(@RequestParam(defaultValue = "0") int size,
                                                      @RequestParam(defaultValue = "0") int page);
}
