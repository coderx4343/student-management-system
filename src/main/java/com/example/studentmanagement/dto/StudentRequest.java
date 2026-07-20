package com.example.studentmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Incoming payload for create/update operations.
 *
 * SRP: keeps API input (and its validation rules) separate from the persistence
 * entity, so the database model and the public contract can evolve independently.
 */
public record StudentRequest(
        @NotBlank(message = "firstName is required") String firstName,
        @NotBlank(message = "lastName is required") String lastName,
        @NotBlank(message = "email is required") @Email(message = "email must be valid") String email,
        @NotNull(message = "age is required") @Min(1) @Max(150) Integer age) {
}
