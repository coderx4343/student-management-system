package com.example.studentmanagement.exception;

/**
 * Thrown when a student cannot be found for a given id.
 *
 * SRP: a dedicated, meaningful exception type keeps error semantics explicit and
 * lets the global handler map it to a clean 404 response.
 */
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long id) {
        super("Student not found with id: " + id);
    }
}
