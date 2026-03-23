package org.example.dto.carsharing;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.validation.carsharing.ValidRentStatus;

import java.time.LocalDateTime;

public record PatchRentRequest(

        @Schema(description = "Время начала аренды", example = "2020-03-16T03:02:03.77")
        @FutureOrPresent(message = "Время начала аренды должно быть в настоящем или будущем")
        LocalDateTime startTime,

        @Schema(description = "Время окончания аренды", example = "2021-10-22T13:02:03.77")
        @Future(message = "Время окончания аренды должно быть в будущем")
        LocalDateTime endTime,

        @Schema(description = "Статус аренды", example = "ACTIVE")
        @ValidRentStatus
        String status
) {
}
