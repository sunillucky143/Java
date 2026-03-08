package com.taskflow.entity;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                              TASK ENTITY                                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Entity with Relationships                                            ║
 * ║                                                                               ║
 * ║ This entity demonstrates:                                                     ║
 * ║ - Many-to-One relationship (Many tasks belong to one user)                    ║
 * ║ - Many-to-Many relationship (Task can have multiple categories)               ║
 * ║ - Using enums for status and priority                                         ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ RELATIONSHIP - @ManyToOne:                                                    ║
 * ║                                                                               ║
 * ║ @ManyToOne                                                                    ║
 * ║   - Many tasks can belong to one user                                         ║
 * ║   - This side OWNS the relationship (has foreign key)                         ║
 * ║                                                                               ║
 * ║ @JoinColumn(name = "user_id")                                                 ║
 * ║   - Specifies the foreign key column name                                     ║
 * ║   - Creates "user_id" column in tasks table                                   ║
 * ║                                                                               ║
 * ║ fetch = FetchType.LAZY                                                        ║
 * ║   - User is loaded only when task.getUser() is called                         ║
 * ║   - Default for @ManyToOne is EAGER (loads immediately)                       ║
 * ║   - LAZY is generally better for performance                                  ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ RELATIONSHIP - @ManyToMany:                                                   ║
 * ║                                                                               ║
 * ║ @ManyToMany                                                                   ║
 * ║   - A task can have multiple categories                                       ║
 * ║   - A category can belong to multiple tasks                                   ║
 * ║   - Creates a JOIN TABLE automatically                                        ║
 * ║                                                                               ║
 * ║ @JoinTable(                                                                   ║
 * ║     name = "task_categories",              -- Join table name                 ║
 * ║     joinColumns = @JoinColumn(name = "task_id"),     -- This entity's FK     ║
 * ║     inverseJoinColumns = @JoinColumn(name = "category_id") -- Other side FK  ║
 * ║ )                                                                             ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields to create:                                                             ║
 * ║ - id (Long) - Primary key                                                     ║
 * ║ - title (String) - Task title, not null, max 100 chars                        ║
 * ║ - description (String) - Task description, max 500 chars                      ║
 * ║ - status (TaskStatus enum) - PENDING, IN_PROGRESS, COMPLETED                  ║
 * ║ - priority (Priority enum) - LOW, MEDIUM, HIGH                                ║
 * ║ - dueDate (LocalDate) - When task should be completed                         ║
 * ║ - createdAt (LocalDateTime) - When task was created                           ║
 * ║ - updatedAt (LocalDateTime) - When task was last updated                      ║
 * ║ - user (User) - @ManyToOne - The user who owns this task                      ║
 * ║ - categories (Set<Category>) - @ManyToMany - Task categories                  ║
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor, @Builder          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Add imports

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

// TODO: Add annotations

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "tasks")

public class Task {

    // TODO: Add @Id and @GeneratedValue
    // private Long id;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: Add @Column(nullable = false, length = 100)
    // private String title;
    @Column(nullable = false, length = 100)
    private String title;

    // TODO: Add @Column(length = 500)
    // private String description;
    @Column(length = 500)
    private String description;

    // TODO: Add @Enumerated(EnumType.STRING)
    // private TaskStatus status;
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    // TODO: Add @Enumerated(EnumType.STRING)
    // private Priority priority;
    @Enumerated(EnumType.STRING)
    private Priority priority;

    // TODO: private LocalDate dueDate;
    private LocalDate dueDate;

    // TODO: private LocalDateTime createdAt;
    private LocalDateTime createdAt;

    // TODO: private LocalDateTime updatedAt;
    private LocalDateTime updatedAt;

    // TODO: Add @ManyToOne relationship with User
    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "user_id", nullable = false)
    // private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // TODO: Add @ManyToMany relationship with Category
    // @ManyToMany
    // @JoinTable(
    //     name = "task_categories",
    //     joinColumns = @JoinColumn(name = "task_id"),
    //     inverseJoinColumns = @JoinColumn(name = "category_id")
    // )
    // private Set<Category> categories;
    @ManyToMany
    @JoinTable(
        name = "task_categories",
        joinColumns = @JoinColumn(name = "task_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    @Builder.Default
    private Set<Category> categories = new HashSet<>();

}
