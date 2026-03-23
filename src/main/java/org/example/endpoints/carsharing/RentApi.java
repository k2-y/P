package org.example.endpoints.carsharing;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.config.CarsApiContractConfig;
import org.example.dto.ErrorResponse;
import org.example.dto.carsharing.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Rents", description = "Управление арендами")
@RequestMapping(value = "/api/rents", produces = MediaType.APPLICATION_JSON_VALUE)
public interface RentApi {
    @Operation(summary = "Создание аренды",
            security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ApiResponse(responseCode = "201", description = "Аренда успешно создана")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    ResponseEntity<EntityModel<RentResponse>> createRent(@Valid @RequestBody CreateRentRequest createRentRequest);


    @Operation(summary = "Получение данных аренды по ID")
    @ApiResponse(responseCode = "200", description = "Аренда найдена")
    @ApiResponse(responseCode = "404", description = "Аренда не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    EntityModel<RentResponse> getRentById(@Parameter(description = "ID аренды",
            example = "1", required = true) @PathVariable Long id);

    @Operation(summary = "Получить список всех аренд с пагинацией и фильтрами")
    @ApiResponse(responseCode = "200", description = "Аренды получены")
    @GetMapping
    PagedModel<EntityModel<RentResponse>> getAllRents(
            @Parameter(description = "Номер страницы", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "ID машины", example = "1")
            @RequestParam(required = false) Long carId,
            @Parameter(description = "ID юзера", example = "1")
            @RequestParam(required = false) Long userId
    );

    @Operation(summary = "Полностью обновить аренду",
            security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER))
    @ApiResponse(responseCode = "200", description = "Аренда обновлена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<RentResponse> updateRent(@Parameter(name = "ID аренды", example = "1") @PathVariable Long id,
                                        @Valid @RequestBody UpdateRentRequest updateRentRequest);

    @Operation(summary = "Частично обновить аренду (например, только продлить время или завершить поездку)", description = "Очень длинное содержание",
    security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER))
    @ApiResponse(responseCode = "200", description = "Аренда обновлена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Аренда не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<RentResponse> patchRent(@Parameter(name = "ID аренды", example = "1", required = true) @PathVariable Long id,
                                       @Valid @RequestBody PatchRentRequest patchRentRequest);

    @Operation(summary = "Отменить аренду", security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER))
    @ApiResponse(responseCode = "204", description = "Аренда отменена")
    @ApiResponse(responseCode = "404", description = "Аренда не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    void deleteRent(@Parameter(name = "ID аренды", example = "1", required = true) @PathVariable Long id);

}
