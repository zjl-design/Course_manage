package com.graduation.enterprisemanagement.training.service;

import com.graduation.enterprisemanagement.training.mapper.TrCourseMapper;
import com.graduation.enterprisemanagement.training.vo.CourseEnrollmentStatVO;
import com.graduation.enterprisemanagement.training.vo.CoursePassRateStatVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingStatService {

    private final TrCourseMapper courseMapper;

    public TrainingStatService(TrCourseMapper courseMapper) {
        this.courseMapper = courseMapper;
    }

    public List<CourseEnrollmentStatVO> statEnrollment() {
        return courseMapper.statEnrollment();
    }

    public List<CoursePassRateStatVO> statPassRate() {
        return courseMapper.statPassRate();
    }
}