package com.mdwiary.gradingsystem.service;

import com.mdwiary.gradingsystem.config.AppConfig;
import com.mdwiary.gradingsystem.dto.StudentDTO;
import com.mdwiary.gradingsystem.mapper.StudentMapper;
import com.mdwiary.gradingsystem.repository.StudentsDAO;

import java.sql.SQLException;
import java.util.Objects;

public class StudentService {

    private final StudentsDAO studentsDAO;

    public StudentService() {
        try {
            this.studentsDAO = new StudentsDAO(AppConfig.getMySqlDataSource());
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public StudentDTO findById(String id) {
        return StudentMapper.toStudentDTO(Objects.requireNonNull(studentsDAO.findById(id).orElse(null)));
    }
}
