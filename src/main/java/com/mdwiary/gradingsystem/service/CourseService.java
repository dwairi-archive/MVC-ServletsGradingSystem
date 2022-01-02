package com.mdwiary.gradingsystem.service;

import com.mdwiary.gradingsystem.domain.Course;
import com.mdwiary.gradingsystem.repository.CourseRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public Course findByNumber(String number) {
        return courseRepository.findByNumber(number).orElseThrow(() -> new RuntimeException("Course not found"));
    }

}
