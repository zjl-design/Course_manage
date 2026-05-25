package com.graduation.enterprisemanagement.training.controller;

import com.graduation.enterprisemanagement.training.service.TrainingStatService;
import com.graduation.enterprisemanagement.training.vo.CourseEnrollmentStatVO;
import com.graduation.enterprisemanagement.training.vo.CoursePassRateStatVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/training/stats")
public class TrainingStatController {

    private final TrainingStatService trainingStatService;

    public TrainingStatController(TrainingStatService trainingStatService) {
        this.trainingStatService = trainingStatService;
    }

    @GetMapping("/enrollment")
    public List<CourseEnrollmentStatVO> statEnrollment() {
        return trainingStatService.statEnrollment();
    }

    @GetMapping("/pass-rate")
    public List<CoursePassRateStatVO> statPassRate() {
        return trainingStatService.statPassRate();
    }
}