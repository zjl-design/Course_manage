package com.graduation.enterprisemanagement.training.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("tr_enrollment")
public class TrEnrollment {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long courseId;

    private Long employeeId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime enrolledAt;

    /** ENROLLED / CANCELED */
    private String status;
}