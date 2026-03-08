package com.taskflow.entity;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                           CATEGORY ENTITY                                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ Categories for organizing tasks (e.g., "Work", "Personal", "Urgent")          ║
 * ║                                                                               ║
 * ║ CONCEPT: Bidirectional @ManyToMany                                            ║
 * ║                                                                               ║
 * ║ Since Task already defines the @ManyToMany with @JoinTable,                   ║
 * ║ this side just references back using "mappedBy"                               ║
 * ║                                                                               ║
 * ║ @ManyToMany(mappedBy = "categories")                                          ║
 * ║   - "categories" refers to the field name in Task entity                      ║
 * ║   - This side does NOT own the relationship                                   ║
 * ║   - No @JoinTable needed here                                                 ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields:                                                                       ║
 * ║ - id (Long) - Primary key                                                     ║
 * ║ - name (String) - Category name, unique, not null                             ║
 * ║ - description (String) - Optional description                                 ║
 * ║ - color (String) - Hex color code for UI (e.g., "#FF5733")                    ║
 * ║ - tasks (Set<Task>) - @ManyToMany(mappedBy = "categories")                    ║
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor, @Builder          ║
 * ║                                                                               ║
 * ║ NOTE: Be careful with @Data on entities with bidirectional relationships!     ║
 * ║ The generated toString() and equals() can cause infinite loops.               ║
 * ║ Solution: Use @ToString.Exclude and @EqualsAndHashCode.Exclude on             ║
 * ║ the relationship field, or use @Getter @Setter instead of @Data              ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Add imports

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;
import java.util.HashSet;


// TODO: Add annotations


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "categories")

public class Category {

    // TODO: Add @Id and @GeneratedValue
    // private Long id;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: Add @Column(unique = true, nullable = false)
    // private String name;
    @Column(unique = true, nullable = false)
    private String name;

    // TODO: Add description field
    // private String description;
    private String description;

    // TODO: Add color field
    // private String color;
    private String color;

    // TODO: Add @ManyToMany(mappedBy = "categories")
    // @ToString.Exclude  // Prevent infinite loop in toString()
    // @EqualsAndHashCode.Exclude  // Prevent infinite loop in equals/hashCode
    // private Set<Task> tasks;
    @ManyToMany(mappedBy = "categories")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Builder.Default
    private Set<Task> tasks = new HashSet<>();

}
