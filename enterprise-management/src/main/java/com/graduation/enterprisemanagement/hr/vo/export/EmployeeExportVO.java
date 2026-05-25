package com.graduation.enterprisemanagement.hr.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeExportVO {

    @ExcelProperty("员工编号")
    private String empNo;

    @ExcelProperty("姓名")
    private String name;

    @ExcelProperty("手机号")
    private String phone;

    @ExcelProperty("邮箱")
    private String email;

    @ExcelProperty("部门")
    private String deptName;

    @ExcelProperty("岗位")
    private String positionName;

    @ExcelProperty("状态")
    private String status;

    @ExcelProperty("入职日期")
    private LocalDate hireDate;
}