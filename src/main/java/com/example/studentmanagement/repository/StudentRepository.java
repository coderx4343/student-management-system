package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pattern: abstracts data access behind a collection-like interface.
 *
 * DIP (Dependency Inversion): the service depends on this abstraction, not on a
 * concrete JDBC/JPA implementation. Spring Data generates the implementation at
 * runtime, so we get CRUD for free without writing boilerplate SQL.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);
}
