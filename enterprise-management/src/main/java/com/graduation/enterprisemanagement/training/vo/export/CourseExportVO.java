package com.graduation.enterprisemanagement.training.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CourseExportVO {

    @ExcelProperty("课程ID")
    private Long id;

    @ExcelProperty("课程名称")
    private String title;

    @ExcelProperty("培训方式")
    private String mode;

    @ExcelProperty("培训地点")
    private String location;

    @ExcelProperty("开始时间")
    private LocalDateTime startTime;

    @ExcelProperty("结束时间")
    private LocalDateTime endTime;

    @ExcelProperty("人数上限")
    private Integer capacity;

    @ExcelProperty("课程状态")
    private String status;
}