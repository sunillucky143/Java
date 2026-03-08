package com.taskflow.repository;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                           USER REPOSITORY                                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Spring Data JPA Repository                                           ║
 * ║                                                                               ║
 * ║ Repository pattern abstracts data access logic.                               ║
 * ║ Spring Data JPA provides automatic implementation!                            ║
 * ║                                                                               ║
 * ║ By extending JpaRepository<Entity, IdType>, you get FREE methods:             ║
 * ║ - save(entity)        : Insert or update                                      ║
 * ║ - findById(id)        : Find by primary key (returns Optional)                ║
 * ║ - findAll()           : Get all records                                       ║
 * ║ - findAll(Pageable)   : Get paginated results                                 ║
 * ║ - deleteById(id)      : Delete by primary key                                 ║
 * ║ - delete(entity)      : Delete entity                                         ║
 * ║ - count()             : Count all records                                     ║
 * ║ - existsById(id)      : Check if exists                                       ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Query Methods (Derived Queries)                                      ║
 * ║                                                                               ║
 * ║ Spring generates SQL from method names automatically!                         ║
 * ║                                                                               ║
 * ║ Examples:                                                                     ║
 * ║ findByUsername(String username)                                               ║
 * ║   -> SELECT * FROM users WHERE username = ?                                   ║
 * ║                                                                               ║
 * ║ findByEmailAndPassword(String email, String password)                         ║
 * ║   -> SELECT * FROM users WHERE email = ? AND password = ?                     ║
 * ║                                                                               ║
 * ║ findByUsernameContaining(String keyword)                                      ║
 * ║   -> SELECT * FROM users WHERE username LIKE '%keyword%'                      ║
 * ║                                                                               ║
 * ║ findByCreatedAtAfter(LocalDateTime date)                                      ║
 * ║   -> SELECT * FROM users WHERE created_at > ?                                 ║
 * ║                                                                               ║
 * ║ Keywords: And, Or, Is, Equals, Between, LessThan, GreaterThan,                ║
 * ║           Like, Contains, StartingWith, EndingWith, OrderBy, Not, In...       ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: @Repository Annotation                                               ║
 * ║                                                                               ║
 * ║ - Marks this interface as a Spring repository bean                            ║
 * ║ - Actually optional when extending JpaRepository (auto-detected)              ║
 * ║ - Enables exception translation (converts DB exceptions to Spring exceptions)║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ 1. Create interface extending JpaRepository<User, Long>                       ║
 * ║                                                                               ║
 * ║ 2. Add custom query methods:                                                  ║
 * ║    - Optional<User> findByUsername(String username)                           ║
 * ║    - Optional<User> findByEmail(String email)                                 ║
 * ║    - Boolean existsByUsername(String username)                                ║
 * ║    - Boolean existsByEmail(String email)                                      ║
 * ║                                                                               ║
 * ║ NOTE: Return Optional<User> for single results - forces null handling!        ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Add imports
// import com.taskflow.entity.User;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;
// import java.util.Optional;
import com.taskflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

// TODO: Add @Repository annotation (optional but good practice)
// TODO: Create interface extending JpaRepository<User, Long>
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}

// public interface UserRepository extends JpaRepository<User, Long> {
//
//     // TODO: Add findByUsername method
//
//     // TODO: Add findByEmail method
//
//     // TODO: Add existsByUsername method
//
//     // TODO: Add existsByEmail method
//
// }
