package com.taskflow.entity;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                              USER ENTITY                                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: JPA Entity                                                           ║
 * ║                                                                               ║
 * ║ An Entity represents a table in the database.                                 ║
 * ║ Each instance of this class = one row in the "users" table.                   ║
 * ║                                                                               ║
 * ║ KEY ANNOTATIONS:                                                              ║
 * ║                                                                               ║
 * ║ @Entity                                                                       ║
 * ║   - Marks this class as a JPA entity (database table)                         ║
 * ║   - Required for JPA to manage this class                                     ║
 * ║                                                                               ║
 * ║ @Table(name = "users")                                                        ║
 * ║   - Specifies the table name (optional, defaults to class name)               ║
 * ║   - "User" is a reserved word in some databases, so we use "users"            ║
 * ║                                                                               ║
 * ║ @Id                                                                           ║
 * ║   - Marks the primary key field                                               ║
 * ║   - Every entity MUST have an @Id                                             ║
 * ║                                                                               ║
 * ║ @GeneratedValue(strategy = GenerationType.IDENTITY)                           ║
 * ║   - Auto-generates ID values                                                  ║
 * ║   - IDENTITY: Uses database auto-increment                                    ║
 * ║   - Other options: SEQUENCE, TABLE, AUTO                                      ║
 * ║                                                                               ║
 * ║ @Column                                                                       ║
 * ║   - Customizes column properties                                              ║
 * ║   - name: Column name in database                                             ║
 * ║   - nullable: Allow NULL values (default true)                                ║
 * ║   - unique: Unique constraint                                                 ║
 * ║   - length: Max length for String columns                                     ║
 * ║                                                                               ║
 * ║ @Enumerated(EnumType.STRING)                                                  ║
 * ║   - Stores enum as string (recommended) vs ordinal (number)                   ║
 * ║   - STRING is safer - adding new enum values won't break existing data        ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ LOMBOK ANNOTATIONS (to reduce boilerplate):                                   ║
 * ║                                                                               ║
 * ║ @Data           - Generates getters, setters, toString, equals, hashCode     ║
 * ║ @NoArgsConstructor - Generates no-argument constructor (required by JPA)     ║
 * ║ @AllArgsConstructor - Generates constructor with all fields                  ║
 * ║ @Builder        - Generates builder pattern for object creation              ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields to create:                                                             ║
 * ║ - id (Long) - Primary key, auto-generated                                     ║
 * ║ - username (String) - Unique, not null, max 50 chars                          ║
 * ║ - email (String) - Unique, not null, max 100 chars                            ║
 * ║ - password (String) - Not null (will store hashed password)                   ║
 * ║ - role (Role enum) - User role (USER, ADMIN)                                  ║
 * ║ - createdAt (LocalDateTime) - When user was created                           ║
 * ║ - updatedAt (LocalDateTime) - When user was last updated                      ║
 * ║                                                                               ║
 * ║ Relationships:                                                                ║
 * ║ - tasks (List<Task>) - One user has many tasks                                ║
 * ║   Use @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)                ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ RELATIONSHIP CONCEPT - @OneToMany:                                            ║
 * ║                                                                               ║
 * ║ mappedBy = "user"                                                             ║
 * ║   - Tells JPA that Task.user owns the relationship                            ║
 * ║   - The foreign key is in the Task table, not here                            ║
 * ║                                                                               ║
 * ║ cascade = CascadeType.ALL                                                     ║
 * ║   - Operations on User cascade to Tasks                                       ║
 * ║   - Delete user -> Delete all their tasks                                     ║
 * ║                                                                               ║
 * ║ fetch = FetchType.LAZY (default for @OneToMany)                               ║
 * ║   - Tasks are loaded only when accessed                                       ║
 * ║   - Better performance than EAGER loading                                     ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

// TODO: Add Lombok annotations (@Data, @NoArgsConstructor, @AllArgsConstructor, @Builder)
// TODO: Add @Entity annotation
// TODO: Add @Table(name = "users") annotation

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")


public class User {

    // TODO: Add @Id and @GeneratedValue annotations
    // private Long id;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: Add @Column with unique=true, nullable=false
    // private String username;
    @Column(unique = true, nullable = false, length = 50)
    private String username;

    // TODO: Add @Column with unique=true, nullable=false
    // private String email;
    @Column(unique = true, nullable = false, length = 100)
    private String email;

    // TODO: Add @Column with nullable=false
    // private String password;
    @Column(nullable = false)
    private String password;

    // TODO: Add @Enumerated(EnumType.STRING)
    // private Role role;
    @Enumerated(EnumType.STRING)
    private Role role;

    // TODO: Add @Column
    // private LocalDateTime createdAt;
    @Column
    private LocalDateTime createdAt;

    // TODO: Add @Column
    // private LocalDateTime updatedAt;
    @Column
    private LocalDateTime updatedAt;

    // TODO: Add @OneToMany relationship
    // private List<Task> tasks;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Task> tasks = new ArrayList<>();

}
