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
import org.example.dto.carsharing.CarRequest;
import org.example.dto.carsharing.CarResponse;
import org.example.dto.carsharing.PatchCarRequest;
import org.example.dto.carsharing.UpdateCarRequest;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Tag(name = "Cars", description = "Управление машинами")
@RequestMapping(value = "/api/cars", produces = MediaType.APPLICATION_JSON_VALUE)
public interface CarApi {

    @Operation(summary = "Получить все машины")
    @ApiResponse(responseCode = "200", description = "Машины получены")
    @GetMapping
    PagedModel<EntityModel<CarResponse>> getAllCars(
            @Parameter(description = "Номер страницы", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size
    );

    @Operation(summary = "Найти машину по ID")
    @ApiResponse(responseCode = "200", description = "Машина найдена")
    @ApiResponse(responseCode = "404", description = "Машина не найдена",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    EntityModel<CarResponse> getCarById(@Parameter(description = "ID машины", required = true, example = "1")
                                        @PathVariable Long id);

    @Operation(summary = "Создать машину",
            security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "201", description = "Машина успешно создана")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<EntityModel<CarResponse>> createCar(@Valid @RequestBody CarRequest carRequest);

    @Operation(summary = "Полностью обновить машину",
            security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER))
    @ApiResponse(responseCode = "200", description = "Машина обновлена",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Машина не найдена",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<CarResponse> updateCar(@Parameter(description = "ID машины", required = true, example = "1") @PathVariable Long id,
                                       @Valid @RequestBody UpdateCarRequest updateCarRequest);

    @Operation(summary = "Частично обновить машину",
            security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER))
    @ApiResponse(responseCode = "200", description = "Машина обновлена",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Машина не найдена",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "Машина с таким номером уже существует",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<CarResponse> patchCar(@Parameter(description = "ID машины", required = true, example = "1") @PathVariable Long id,
                                      @Valid @RequestBody PatchCarRequest patchCarRequest);

    @Operation(summary = "Удалить машину",
            security = @SecurityRequirement(name = CarsApiContractConfig.SECURITY_SCHEME_BEARER))
    @ApiResponse(responseCode = "204", description = "Машина удалена")
    @ApiResponse(responseCode = "404", description = "Машина не найдена",
    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(value = "/{id}")
    void deleteCar(@Parameter(description = "ID машины", required = true, example = "1") @PathVariable Long id);

    /*@ApiResponse(responseCode = "200", description = "Список книг автора")
    @ApiResponse(responseCode = "404", description = "Автор не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{carId}/books")
    PagedModel<EntityModel<BookResponse>> getBooksByAuthor(
            @Parameter(description = "ID автора", required = true, example = "1") @PathVariable Long carId,
            @Parameter(description = "Номер страницы (0..N)", example = "0") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы", example = "20") @RequestParam(defaultValue = "20") int size
    );*/
}
