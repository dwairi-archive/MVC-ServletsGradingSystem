package com.mdwiary.gradingsystem.service;

import com.mdwiary.gradingsystem.domain.Student;
import com.mdwiary.gradingsystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student findByNumber(String studentNumber) {
        return studentRepository.findByNumber(studentNumber).orElseThrow(() -> new RuntimeException("Student not found"));
    }
}
