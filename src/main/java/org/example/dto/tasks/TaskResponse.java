package org.example.dto.tasks;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Relation(collectionRelation = "tasks", itemRelation = "task")
public class TaskResponse extends RepresentationModel<TaskResponse> {
    private Long id;
    private String title;
    private LocalDateTime deadline;
    private Integer estimateHours;
    private String status;
}
