package com.mdwiary.gradingsystem.service;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.mdwiary.gradingsystem.domain.Student;
import com.mdwiary.gradingsystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class LoginService {

    private final StudentRepository studentRepository;

    public boolean authenticate(String number, String password) {
        Optional<Student> studentOptional = studentRepository.findByNumber(number);
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            return BCrypt.verifyer().verify(password.toCharArray(), student.getPassword()).verified;
        }
        return false;
    }
}
