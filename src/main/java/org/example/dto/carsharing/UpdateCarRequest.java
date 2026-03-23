package org.example.dto.carsharing;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Полное обновление машины")
public record UpdateCarRequest(

        @Schema(description = "Марка", example = "Lada", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Марка не может быть пустой")
        @Size(min = 1, max = 50, message = "Марка не может превышать 50 символов")
        String brand,

        @Schema(description = "Модель машины", example = "Largus", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Модель не может быть пустой")
        @Size(min = 1, max = 50, message = "Модель не может превышать 50 символов")
        String model,

        @Schema(description = "Год выпуска машины", example = "2025", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Год выпуска не может быть null")
        @Positive(message = "Год выпуска должен быть больше 0")
        Integer productionYear,

        @Schema(description = "Пробег машины",example = "2000", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Пробег не может быть null")
        @PositiveOrZero(message = "Пробег должен быть больше или равен 0")
        Integer mileage,

        @Schema(description = "Статус машины", example = "AVAILABLE", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Статус не может быть пустой")
        String status
) {
}
