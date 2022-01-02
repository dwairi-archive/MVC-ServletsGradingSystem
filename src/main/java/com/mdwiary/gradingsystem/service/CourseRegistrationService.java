package com.mdwiary.gradingsystem.service;

import com.mdwiary.gradingsystem.domain.Course;
import com.mdwiary.gradingsystem.domain.CourseRegistration;
import com.mdwiary.gradingsystem.dto.CourseRegistrationDTO;
import com.mdwiary.gradingsystem.dto.CourseSummaryDTO;
import com.mdwiary.gradingsystem.mapper.CourseRegistrationMapper;
import com.mdwiary.gradingsystem.repository.CourseRegistrationRepository;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class CourseRegistrationService {

    private final CourseRegistrationRepository courseRegistrationRepository;
    private final CourseService courseService;

    public List<CourseRegistrationDTO> findAllByStudentNumber(String studentNumber) {
        return courseRegistrationRepository.findAllByStudentNumber(studentNumber)
                .stream().map(CourseRegistrationMapper.INSTANCE::toCourseRegistrationDTO).collect(Collectors.toList());
    }

    public CourseSummaryDTO findCourseSummary(String courseNumber) {
        Course course = courseService.findByNumber(courseNumber);
        List<Double> grades = courseRegistrationRepository.findAllByCourseNumber(course.getNumber())
                .stream().map(CourseRegistration::getGrade).collect(Collectors.toList());

        double avg = calculateAverage(grades);
        double median = calculateMedian(grades);
        double highestMark = Collections.max(grades);
        double lowestMark = Collections.min(grades);

        return CourseSummaryDTO.builder()
                .courseNumber(course.getNumber())
                .courseName(course.getName())
                .average(avg)
                .median(median)
                .highestMark(highestMark)
                .lowestMark(lowestMark)
                .build();
    }

    private double calculateMedian(List<Double> grades) {
        if (grades.size() < 1) {
            return 0;
        }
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
