package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.dto.StudentResponse;

import java.util.List;

/**
 * Business operations for managing students.
 *
 * ISP (Interface Segregation): a small, focused contract exposing only the CRUD
 * use cases clients actually need.
 * DIP (Dependency Inversion): controllers depend on this interface, allowing the
 * implementation to be swapped or mocked without touching the web layer.
 * OCP (Open/Closed): new behaviour can be added via a new implementation instead
 * of modifying existing consumers.
 */
public interface StudentService {

    StudentResponse create(StudentRequest request);

    List<StudentResponse> getAll();

    StudentResponse getById(Long id);

    StudentResponse update(Long id, StudentRequest request);

    void delete(Long id);
}
