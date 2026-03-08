package com.taskflow.dto.request;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                       TASK REQUEST DTO                                        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ DTO for creating/updating tasks.                                              ║
 * ║                                                                               ║
 * ║ CONCEPT: Handling Enums in DTOs                                               ║
 * ║                                                                               ║
 * ║ You can use enum types directly - Jackson handles conversion:                 ║
 * ║ private TaskStatus status;  // JSON: "status": "IN_PROGRESS"                  ║
 * ║                                                                               ║
 * ║ CONCEPT: Date Handling                                                        ║
 * ║                                                                               ║
 * ║ @JsonFormat controls date serialization:                                      ║
 * ║ @JsonFormat(pattern = "yyyy-MM-dd")                                           ║
 * ║ private LocalDate dueDate;  // JSON: "dueDate": "2024-12-31"                  ║
 * ║                                                                               ║
 * ║ Use @Future to validate date is in future:                                    ║
 * ║ @Future(message = "Due date must be in the future")                           ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields:                                                                       ║
 * ║ - title: @NotBlank, @Size(max = 100)                                          ║
 * ║ - description: @Size(max = 500)                                               ║
 * ║ - status: TaskStatus (enum)                                                   ║
 * ║ - priority: Priority (enum)                                                   ║
 * ║ - dueDate: LocalDate                                                          ║
 * ║ - categoryIds: Set<Long> (IDs of categories to assign)                        ║
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor, @Builder          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement
import com.taskflow.entity.TaskStatus;
import com.taskflow.entity.Priority;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TaskRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must be at most 100 characters")
    private String title;

    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    private TaskStatus status;

    private Priority priority;

    @Future(message = "Due date must be in the future")
    private LocalDate dueDate;

    private Set<Long> categoryIds;  // IDs of categories to assign

}

