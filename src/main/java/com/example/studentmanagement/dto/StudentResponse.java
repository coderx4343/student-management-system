package com.example.studentmanagement.dto;

import com.example.studentmanagement.model.Student;

/**
 * Outgoing representation returned by the API.
 *
 * SRP: shapes what clients see and hides internal entity details. The static
 * factory centralises entity-to-response mapping in one place.
 */
public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        Integer age) {

    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getAge());
    }
}
