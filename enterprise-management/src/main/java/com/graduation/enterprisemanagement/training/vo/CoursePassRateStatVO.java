package com.graduation.enterprisemanagement.training.vo;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CoursePassRateStatVO {

    private Long courseId;
    private String courseTitle;
    private Long totalCount;
    private Long passCount;
    private BigDecimal passRate;
}