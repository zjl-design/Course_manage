package com.graduation.enterprisemanagement.training.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("tr_course")
public class TrCourse {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;        // 课程名称
    private Long categoryId;     // 类别ID
    private Long instructorId;   // 讲师ID
    private String mode;         // ONLINE/OFFLINE
    private String location;     // 地点（线下）
    private String content;      // 内容介绍
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    private Integer capacity;    // 人数上限
    private String status;       // NOT_STARTED/ONGOING/FINISHED
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}
