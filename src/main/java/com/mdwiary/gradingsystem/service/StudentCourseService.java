package com.mdwiary.gradingsystem.service;

import com.mdwiary.gradingsystem.config.AppConfig;
import com.mdwiary.gradingsystem.domain.Course;
import com.mdwiary.gradingsystem.dto.CourseStatisticsDTO;
import com.mdwiary.gradingsystem.dto.StudentCourseDTO;
import com.mdwiary.gradingsystem.mapper.StudentCourseMapper;
import com.mdwiary.gradingsystem.repository.CourseDAO;
import com.mdwiary.gradingsystem.repository.StudentCourseDAO;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class StudentCourseService {

    private final StudentCourseDAO studentCourseDAO;
    private final CourseDAO courseDAO;

    public StudentCourseService() {
        try {
            this.studentCourseDAO = new StudentCourseDAO(AppConfig.getMySqlDataSource());
            this.courseDAO = new CourseDAO(AppConfig.getMySqlDataSource());
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public List<StudentCourseDTO> findAllCourses(String studentId) throws SQLException {
        return StudentCourseMapper.toStudentCourseDTO(studentCourseDAO.findAll(studentId));
    }

    public CourseStatisticsDTO getCourseStatistics(String courseId) throws SQLException {

        Optional<Course> courseOptional = courseDAO.findById(courseId);
        if (courseOptional.isPresent()) {
            Course course = courseOptional.get();
            List<Double> grades = studentCourseDAO.getCourseGrades(course.getId());
            double avg = calculateAverage(grades);
            double median = calculateMedian(grades);
            double highestMark = grades.stream().max(Double::compareTo).orElse(0.0);
            double lowestMark = grades.stream().min(Double::compareTo).orElse(0.0);

            CourseStatisticsDTO statistics = CourseStatisticsDTO.builder()
                    .number(courseId)
                    .name(course.getName())
                    .gradesAvg(avg)
                    .median(median)
                    .highestMark(highestMark)
                    .lowestMark(lowestMark)
                    .build();

            return statistics;
        }
        return null;
    }

    private double calculateMedian(List<Double> grades) {
        Collections.sort(grades);
        int size = grades.size();
        if (size % 2 == 0)
            return (grades.get(size / 2) + grades.get(size / 2 - 1)) / 2;
        return grades.get(size / 2);
    }

    private double calculateAverage(List<Double> grades) {
        return grades.stream().mapToDouble(x -> x).average().orElse(Double.NaN);
    }
}
