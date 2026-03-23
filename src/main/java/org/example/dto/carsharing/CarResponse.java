package org.example.dto.carsharing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;


@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "cars", itemRelation = "car")
@Schema(description = "Информация о машине")
public class CarResponse extends RepresentationModel<CarResponse> {

    @Schema(description = "Уникальный идентификатор машины", example = "1")
    private final Long id;

    @Schema(description = "Марка", example = "Lada")
    private final String brand;

    @Schema(description = "Модель машины", example = "Largus")
    private final String model;

    @Schema(description = "Год выпуска машины", example = "2025")
    private final Integer productionYear;

    @Schema(description = "Пробег машины",example = "2000")
    private final Integer mileage;

    @Schema(description = "Статус машины", example = "AVAILABLE")
    private final String status;
    
}
