package com.graduation.enterprisemanagement.training.service;

import com.graduation.enterprisemanagement.training.mapper.TrCourseMapper;
import com.graduation.enterprisemanagement.training.vo.export.CourseExportVO;
import com.graduation.enterprisemanagement.training.vo.export.EnrollmentExportVO;
import com.graduation.enterprisemanagement.training.vo.export.RecordExportVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingExportService {

    private final TrCourseMapper trCourseMapper;

    public TrainingExportService(TrCourseMapper trCourseMapper) {
        this.trCourseMapper = trCourseMapper;
    }

    /**
     * 导出培训报名名单
     */
    public List<EnrollmentExportVO> exportEnrollment() {
        return trCourseMapper.exportEnrollment();
    }

    /**
     * 导出培训考核结果
     */
    public List<RecordExportVO> exportRecord() {
        return trCourseMapper.exportRecord();
    }

    /**
     * 导出培训课程信息
     */
    public List<CourseExportVO> exportCourse() {
        return trCourseMapper.exportCourse();
    }
}