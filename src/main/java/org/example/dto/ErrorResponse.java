package org.example.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

/**
 * Стандартный ответ об ошибке по формату RFC 7807 Problem Details.
 *
 * type — машиночитаемый идентификатор типа ошибки, клиент может программно на него реагировать.
 * fieldErrors — список ошибок по отдельным полям, удобно для отображения форм.
 * timestamp + instance — упрощают поиск ошибки в логах.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Стандартный ответ об ошибке (RFC 7807 Problem Details)")
public record ErrorResponse(

        @Schema(description = "HTTP статус-код", example = "404")
        int status,

        @Schema(
                description = "URI-идентификатор типа ошибки. Машиночитаемый; клиент может switch по нему.",
                example = "https://api.carsharing.com/problems/resource-not-found"
        )
        String type,

        @Schema(description = "Краткое человекочитаемое название типа ошибки", example = "Ресурс не найден")
        String title,

        @Schema(description = "Детальное описание конкретного случая ошибки", example = "Машина с carId=42 не существует")
        String detail,

        @Schema(description = "URI запроса, приведшего к ошибке", example = "/api/cars/42")
        String instance,

        @Schema(description = "Момент возникновения ошибки (UTC)", example = "2026-03-21T18:15:30Z")
        Instant timestamp,

        @Schema(description = "Ошибки по отдельным полям (заполняется только для 400 Bad Request с ошибками валидации)")
        List<FieldError> fieldErrors
) {

    /**
     * Ошибка валидации конкретного поля запроса.
     */
    @Schema(description = "Ошибка валидации поля")
    public record FieldError(

            @Schema(description = "Имя невалидного поля", example = "productionYear")
            String field,

            @Schema(description = "Значение, которое было отклонено", example = "-5")
            Object rejectedValue,

            @Schema(description = "Причина отклонения", example = "Год выпуска должен быть больше 0")
            String message
    ) {}
}