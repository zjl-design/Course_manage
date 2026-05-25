package com.graduation.enterprisemanagement.hr.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("hr_employee")
public class HrEmployee {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String empNo;
    private String name;
    private String phone;
    private String email;

    private Long deptId;
    private Long positionId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;

    /** ON_JOB / PROBATION / LEFT / DISABLED */
    private String status;

    private String remark;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}
