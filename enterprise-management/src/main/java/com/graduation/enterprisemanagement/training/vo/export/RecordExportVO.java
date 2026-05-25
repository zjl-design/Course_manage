package com.graduation.enterprisemanagement.training.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RecordExportVO {

    @ExcelProperty("课程名称")
    private String courseTitle;

    @ExcelProperty("员工姓名")
    private String employeeName;

    @ExcelProperty("出勤情况")
    private String attendance;

    @ExcelProperty("成绩")
    private BigDecimal score;

    @ExcelProperty("考核结果")
    private String result;

    @ExcelProperty("评价")
    private String evaluation;

    @ExcelProperty("记录时间")
    private LocalDateTime recordedAt;
}