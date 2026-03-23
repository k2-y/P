package org.example.dto.carsharing;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

@Schema(description = "Запрос на создание аренды")
public record CreateRentRequest (
        @Schema(description = "ID машины", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "ID не может быть null")
        @Positive(message = "ID должно быть положительным")
        Long carId,

        @Schema(description = "ID пользователя", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "ID не может быть null")
        @Positive(message = "ID должно быть положительным")
        Long userId,

        @Schema(description = "Время начала аренды", example = "2020-03-16T03:02:03.77", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Время начала аренды не может быть пустым")
        @FutureOrPresent(message = "Время начала аренды должно быть в настоящем или будущем")
        LocalDateTime startTime,

        @Schema(description = "Время окончания аренды",example = "2021-10-22T13:02:03.77", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Время окончания аренды не может быть пустым")
        @Future(message = "Время окончания аренды должно быть в будущем")
        LocalDateTime endTime
) {
}
