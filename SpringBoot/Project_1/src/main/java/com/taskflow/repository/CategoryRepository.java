package com.taskflow.repository;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                         CATEGORY REPOSITORY                                   ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ Simple repository for Category entity.                                        ║
 * ║                                                                               ║
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ 1. Extend JpaRepository<Category, Long>                                       ║
 * ║                                                                               ║
 * ║ 2. Add query methods:                                                         ║
 * ║    - Optional<Category> findByName(String name)                               ║
 * ║    - Boolean existsByName(String name)                                        ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Add imports and create interface
import com.taskflow.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);

    Boolean existsByName(String name);
}

