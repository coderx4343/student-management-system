package com.example.studentmanagement.service.impl;

import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default implementation of {@link StudentService}.
 *
 * SRP: holds the CRUD business logic only; HTTP handling stays in the controller
 * and data access stays in the repository.
 * DIP: depends on the {@link StudentRepository} abstraction, injected via the
 * constructor (constructor injection keeps the class easy to test and its
 * dependencies explicit).
 * LSP (Liskov Substitution): fully honours the {@link StudentService} contract,
 * so it can substitute the interface anywhere without surprising callers.
 */
@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentResponse create(StudentRequest request) {
        Student student = new Student(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.age());
        return StudentResponse.from(studentRepository.save(student));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAll() {
        return studentRepository.findAll().stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return StudentResponse.from(findStudentOrThrow(id));
    }

    @Override
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = findStudentOrThrow(id);
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setAge(request.age());
        return StudentResponse.from(studentRepository.save(student));
    }

    @Override
    public void delete(Long id) {
        Student student = findStudentOrThrow(id);
        studentRepository.delete(student);
    }

    private Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }
}
