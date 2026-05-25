package com.graduation.enterprisemanagement.training.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CourseSaveDTO {
    private Long id;             // 修改时需要，用于标识要更新的记录
    private String title;
    private Long categoryId;
    private Long instructorId;
    private String mode;          // ONLINE / OFFLINE
    private String location;
    private String content;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer capacity;
    private String status;        // NOT_STARTED / ONGOING / FINISHED
}
