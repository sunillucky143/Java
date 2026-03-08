package com.taskflow.dto.response;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                     TASK RESPONSE DTO                                         ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ Response DTO for task data.                                                   ║
 * ║                                                                               ║
 * ║ CONCEPT: Why Response DTO != Entity                                           ║
 * ║                                                                               ║
 * ║ Entity Task has:                                                              ║
 * ║ - User object (full user with password!)                                      ║
 * ║ - Set<Category> with bidirectional reference                                  ║
 * ║                                                                               ║
 * ║ Response DTO has:                                                             ║
 * ║ - userId (just the ID, not full user)                                         ║
 * ║ - categoryNames (just names, not full objects)                                ║
 * ║ - No sensitive data, no circular references                                   ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields:                                                                       ║
 * ║ - id: Long                                                                    ║
 * ║ - title: String                                                               ║
 * ║ - description: String                                                         ║
 * ║ - status: String (or TaskStatus enum)                                         ║
 * ║ - priority: String (or Priority enum)                                         ║
 * ║ - dueDate: LocalDate                                                          ║
 * ║ - createdAt: LocalDateTime                                                    ║
 * ║ - updatedAt: LocalDateTime                                                    ║
 * ║ - username: String (owner's username, not full user)                          ║
 * ║ - categories: List<String> (category names)                                   ║
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @Builder, @AllArgsConstructor, @NoArgsConstructor          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TaskResponse {
    private Long id;

    private String title;

    private String description;

    private String status;

    private String priority;

    private LocalDate dueDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String username;  // Just usename, not full user Object

    private List<String> categories;  // Just category names, not full objects

}
