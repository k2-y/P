package org.example.dto.carsharing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "rents", itemRelation = "rent")
@Schema(description = "Информация об аренде")
public class RentResponse extends RepresentationModel<RentResponse> {

    @Schema(description = "ID аренды", example = "1")
    private final Long id;

    @Schema(description = "ID машины", example = "1")
    private final Long carId;

    @Schema(description = "ID пользователя", example = "1")
    private final Long userId;

    @Schema(description = "Время начала аренды", example = "2020-03-16T03:02:03.77")
    private final LocalDateTime startTime;

    @Schema(description = "Время окончания аренды",example = "2021-10-22T13:02:03.77")
    private final LocalDateTime endTime;

    @Schema(description = "Статус аренды", example = "CREATED")
    private final String status;
}
