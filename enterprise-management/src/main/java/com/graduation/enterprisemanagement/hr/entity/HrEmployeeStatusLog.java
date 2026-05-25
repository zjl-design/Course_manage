package com.graduation.enterprisemanagement.hr.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hr_employee_status_log")
public class HrEmployeeStatusLog {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long employeeId;
    private String oldStatus;
    private String newStatus;
    private String changeReason;
    private LocalDateTime changedAt;
}
