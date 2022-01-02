package com.mdwiary.gradingsystem.service;

import com.mdwiary.gradingsystem.config.AppConfig;
import com.mdwiary.gradingsystem.domain.Student;
import com.mdwiary.gradingsystem.repository.StudentsDAO;

import java.sql.SQLException;
import java.util.Optional;

public class LoginService {

    private final StudentsDAO studentsDAO;

    public LoginService() {
        try {
            this.studentsDAO = new StudentsDAO(AppConfig.getMySqlDataSource());
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public boolean authenticate(String id, String password) {
        Optional<Student> studentOptional = studentsDAO.findById(id);
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            return student.getPassword().equals(password);
        }
        return false;
    }
}
