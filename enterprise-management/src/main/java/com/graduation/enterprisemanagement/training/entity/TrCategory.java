package com.graduation.enterprisemanagement.training.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tr_category")
public class TrCategory {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String description;
}