package com.graduation.enterprisemanagement.hr.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class DepartmentExportVO {

    @ExcelProperty("部门ID")
    private Long id;

    @ExcelProperty("部门名称")
    private String name;

    @ExcelProperty("父部门ID")
    private Long parentId;

    @ExcelProperty("状态")
    private Integer status;
}