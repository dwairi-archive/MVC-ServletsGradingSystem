package com.mdwiary.gradingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
public class CourseSummaryDTO implements Serializable {

    private String courseNumber;
    private String courseName;
    private double average;
    private double median;
    private double highestMark;
    private double lowestMark;

}
