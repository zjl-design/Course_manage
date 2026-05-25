package com.graduation.enterprisemanagement.training.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("tr_record")
public class TrRecord {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long courseId;

    private Long employeeId;

    /** PRESENT / ABSENT */
    private String attendance;

    /** 0-100，decimal(5,2) */
    private BigDecimal score;

    /** PASS / FAIL */
    private String result;

    private String evaluation;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime recordedAt;
}