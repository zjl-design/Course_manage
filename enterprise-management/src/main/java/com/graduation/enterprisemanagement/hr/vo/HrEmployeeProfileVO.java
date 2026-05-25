package com.graduation.enterprisemanagement.hr.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class HrEmployeeProfileVO {

    private Long id;
    private String empNo;
    private String name;
    private String phone;
    private String email;

    private Long deptId;
    private String deptName;

    private Long positionId;
    private String positionName;

    private LocalDate hireDate;
    private String status;
    private String remark;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private List<StatusLogItem> statusLogs;

    @Data
    public static class StatusLogItem {
        private Long id;
        private String oldStatus;
        private String newStatus;
        private String changeReason;
        private LocalDateTime changedAt;
    }
}