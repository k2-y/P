package org.example.dto.carsharing;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import org.example.validation.carsharing.ValidCarStatus;

@Schema(description = "Частичное обновление машины")
public record PatchCarRequest(
        @Schema(description = "Марка", example = "Lada")
        @Size(min = 1, max = 50, message = "Марка не может превышать 50 символов")
        String brand,

        @Schema(description = "Модель машины", example = "Largus")
        @Size(min = 1, max = 50, message = "Модель не может превышать 50 символов")
        String model,

        @Schema(description = "Год выпуска машины", example = "2025")
        @Positive(message = "Год выпуска должен быть больше 0")
        Integer productionYear,

        @Schema(description = "Пробег машины",example = "2000")
        @PositiveOrZero(message = "Пробег должен быть больше или равен 0")
        Integer mileage,

        @Schema(description = "Статус машины", example = "AVAILABLE")
        @ValidCarStatus
        String status
) {

}
