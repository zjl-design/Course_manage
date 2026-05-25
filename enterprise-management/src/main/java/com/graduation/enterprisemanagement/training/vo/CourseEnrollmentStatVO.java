package com.graduation.enterprisemanagement.training.vo;

import lombok.Data;

@Data
public class CourseEnrollmentStatVO {
    private Long courseId;
    private String courseTitle;
    private Long enrolledCount;
}