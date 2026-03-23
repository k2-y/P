package org.example.dto.tasks;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record TaskRequest(
        @NotBlank
        @Size(min = 3, max = 50)
        String title,

        @NotNull
        @Future
        LocalDateTime deadline,

        @Positive
        Integer estimateHours

) {
}
