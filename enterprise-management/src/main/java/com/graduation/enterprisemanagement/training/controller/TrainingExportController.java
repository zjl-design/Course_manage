package com.graduation.enterprisemanagement.training.controller;

import com.alibaba.excel.EasyExcel;
import com.graduation.enterprisemanagement.training.service.TrainingExportService;
import com.graduation.enterprisemanagement.training.vo.export.CourseExportVO;
import com.graduation.enterprisemanagement.training.vo.export.EnrollmentExportVO;
import com.graduation.enterprisemanagement.training.vo.export.RecordExportVO;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/training/export")
public class TrainingExportController {

    private final TrainingExportService trainingExportService;

    public TrainingExportController(TrainingExportService trainingExportService) {
        this.trainingExportService = trainingExportService;
    }

    /**
     * 设置响应头，告诉浏览器下载 Excel 文件
     */
    private void setExcelResponseHeader(HttpServletResponse response, String fileName) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");

        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        response.setHeader(
                "Content-Disposition",
                "attachment;filename*=utf-8''" + encodedFileName + ".xlsx"
        );
    }

    /**
     * 导出培训报名名单
     */
    @GetMapping("/enrollment")
    public void exportEnrollment(HttpServletResponse response) throws IOException {
        setExcelResponseHeader(response, "培训报名名单");

        List<EnrollmentExportVO> dataList = trainingExportService.exportEnrollment();

        EasyExcel.write(response.getOutputStream(), EnrollmentExportVO.class)
                .sheet("报名名单")
                .doWrite(dataList);
    }

    /**
     * 导出培训考核结果
     */
    @GetMapping("/record")
    public void exportRecord(HttpServletResponse response) throws IOException {
        setExcelResponseHeader(response, "培训考核结果");

        List<RecordExportVO> dataList = trainingExportService.exportRecord();

        EasyExcel.write(response.getOutputStream(), RecordExportVO.class)
                .sheet("考核结果")
                .doWrite(dataList);
    }

    /**
     * 导出培训课程信息
     */
    @GetMapping("/course")
    public void exportCourse(HttpServletResponse response) throws IOException {
        setExcelResponseHeader(response, "培训课程信息");

        List<CourseExportVO> dataList = trainingExportService.exportCourse();

        EasyExcel.write(response.getOutputStream(), CourseExportVO.class)
                .sheet("课程信息")
                .doWrite(dataList);
    }
}