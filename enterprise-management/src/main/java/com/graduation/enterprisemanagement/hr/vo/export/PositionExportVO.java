package com.graduation.enterprisemanagement.hr.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class PositionExportVO {

    @ExcelProperty("岗位ID")
    private Long id;

    @ExcelProperty("岗位名称")
    private String name;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("状态")
    private Integer status;
}