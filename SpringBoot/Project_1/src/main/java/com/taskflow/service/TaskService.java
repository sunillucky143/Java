package com.taskflow.service;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                           TASK SERVICE                                        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ Service layer for task business logic.                                        ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Entity ↔ DTO Conversion                                              ║
 * ║                                                                               ║
 * ║ Service receives DTOs from controller and returns DTOs/Entities.              ║
 * ║ Conversion can be done:                                                       ║
 * ║                                                                               ║
 * ║ OPTION 1: Manual mapping (simple, no extra dependencies)                      ║
 * ║   private TaskResponse toResponse(Task task) {                                ║
 * ║       return TaskResponse.builder()                                           ║
 * ║           .id(task.getId())                                                   ║
 * ║           .title(task.getTitle())                                             ║
 * ║           .build();                                                           ║
 * ║   }                                                                           ║
 * ║                                                                               ║
 * ║ OPTION 2: Using MapStruct (generates mapping code at compile time)            ║
 * ║   @Mapper(componentModel = "spring")                                          ║
 * ║   public interface TaskMapper {                                               ║
 * ║       TaskResponse toResponse(Task task);                                     ║
 * ║   }                                                                           ║
 * ║                                                                               ║
 * ║ We'll use manual mapping for learning - it's clearer what's happening.        ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Inject:                                                                       ║
 * ║ - TaskRepository                                                              ║
 * ║ - UserRepository                                                              ║
 * ║ - CategoryRepository                                                          ║
 * ║                                                                               ║
 * ║ Methods to implement:                                                         ║
 * ║                                                                               ║
 * ║ 1. createTask(TaskRequest request, Long userId)                               ║
 * ║    - Find user by ID                                                          ║
 * ║    - Create Task entity from request                                          ║
 * ║    - Set user, createdAt, default status                                      ║
 * ║    - Find categories by IDs if provided                                       ║
 * ║    - Save and return TaskResponse                                             ║
 * ║                                                                               ║
 * ║ 2. getTaskById(Long taskId, Long userId)                                      ║
 * ║    - Find task, verify it belongs to user                                     ║
 * ║    - Convert to response                                                      ║
 * ║                                                                               ║
 * ║ 3. getAllTasksByUser(Long userId, Pageable pageable)                          ║
 * ║    - Return Page<TaskResponse>                                                ║
 * ║                                                                               ║
 * ║ 4. updateTask(Long taskId, TaskRequest request, Long userId)                  ║
 * ║    - Find task, verify ownership                                              ║
 * ║    - Update fields                                                            ║
 * ║    - Set updatedAt                                                            ║
 * ║                                                                               ║
 * ║ 5. deleteTask(Long taskId, Long userId)                                       ║
 * ║    - Find task, verify ownership                                              ║
 * ║    - Delete                                                                   ║
 * ║                                                                               ║
 * ║ 6. getTasksByStatus(Long userId, TaskStatus status)                           ║
 * ║                                                                               ║
 * ║ Helper methods:                                                               ║
 * ║ - private TaskResponse mapToResponse(Task task)                               ║
 * ║ - private Task mapToEntity(TaskRequest request)                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement
