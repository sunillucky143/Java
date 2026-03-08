package com.taskflow.repository;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                           TASK REPOSITORY                                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Advanced Query Methods                                               ║
 * ║                                                                               ║
 * ║ This repository demonstrates more complex queries:                            ║
 * ║ - Finding by relationship (tasks by user)                                     ║
 * ║ - Filtering by enum values                                                    ║
 * ║ - Pagination and sorting                                                      ║
 * ║ - Custom JPQL queries                                                         ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: @Query Annotation (Custom JPQL/SQL)                                  ║
 * ║                                                                               ║
 * ║ When derived queries get too complex, use @Query:                             ║
 * ║                                                                               ║
 * ║ JPQL (Java Persistence Query Language):                                       ║
 * ║ @Query("SELECT t FROM Task t WHERE t.user.id = :userId AND t.status = :status")
 * ║ List<Task> findByUserAndStatus(@Param("userId") Long userId,                  ║
 * ║                                @Param("status") TaskStatus status);           ║
 * ║                                                                               ║
 * ║ Native SQL (when you need database-specific features):                        ║
 * ║ @Query(value = "SELECT * FROM tasks WHERE ...", nativeQuery = true)           ║
 * ║                                                                               ║
 * ║ @Param binds method parameters to query parameters                            ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Pagination with Page and Pageable                                    ║
 * ║                                                                               ║
 * ║ Add Pageable as last parameter to get paginated results:                      ║
 * ║                                                                               ║
 * ║ Page<Task> findByUserId(Long userId, Pageable pageable);                      ║
 * ║                                                                               ║
 * ║ Usage in service:                                                             ║
 * ║ Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").desc());  ║
 * ║ Page<Task> tasks = taskRepository.findByUserId(userId, pageable);             ║
 * ║                                                                               ║
 * ║ Page object contains:                                                         ║
 * ║ - getContent() - List of items                                                ║
 * ║ - getTotalElements() - Total count                                            ║
 * ║ - getTotalPages() - Total pages                                               ║
 * ║ - getNumber() - Current page number                                           ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ 1. Extend JpaRepository<Task, Long>                                           ║
 * ║                                                                               ║
 * ║ 2. Add query methods:                                                         ║
 * ║    - List<Task> findByUserId(Long userId)                                     ║
 * ║    - List<Task> findByUserIdAndStatus(Long userId, TaskStatus status)         ║
 * ║    - List<Task> findByUserIdAndPriority(Long userId, Priority priority)       ║
 * ║    - Page<Task> findByUserId(Long userId, Pageable pageable)                  ║
 * ║    - List<Task> findByDueDateBefore(LocalDate date)  // Overdue tasks         ║
 * ║    - List<Task> findByUserIdOrderByDueDateAsc(Long userId)                    ║
 * ║                                                                               ║
 * ║ 3. (Optional) Add a custom @Query:                                            ║
 * ║    @Query("SELECT t FROM Task t WHERE t.user.id = :userId " +                 ║
 * ║           "AND t.status != 'COMPLETED' ORDER BY t.priority DESC")             ║
 * ║    List<Task> findPendingTasksByUserSortedByPriority(@Param("userId") Long id);
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Add imports
import com.taskflow.entity.Task;
import com.taskflow.entity.TaskStatus;
import com.taskflow.entity.Priority;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;


// TODO: Create interface

// public interface TaskRepository extends JpaRepository<Task, Long> {
//
//     // TODO: Add query methods
//
// }

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);

    List<Task> findByUserIdAndStatus(Long userId, TaskStatus status);

    List<Task> findByUserIdAndPriority(Long userId, Priority priority);

    Page<Task> findByUserId(Long userId, Pageable pageable);

    List<Task> findByDueDateBefore(LocalDate date);

    List<Task> findByUserIdOrderByDueDateAsc(Long userId);
}
