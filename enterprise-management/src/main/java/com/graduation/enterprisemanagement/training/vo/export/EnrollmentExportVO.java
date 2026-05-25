package com.graduation.enterprisemanagement.training.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EnrollmentExportVO {

    @ExcelProperty("课程ID")
    private Long courseId;

    @ExcelProperty("课程名称")
    private String courseTitle;

    @ExcelProperty("员工ID")
    private Long employeeId;

    @ExcelProperty("员工姓名")
    private String employeeName;

    @ExcelProperty("报名时间")
    private LocalDateTime enrolledAt;

    @ExcelProperty("报名状态")
    private String status;
}