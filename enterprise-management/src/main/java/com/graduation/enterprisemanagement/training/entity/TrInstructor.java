package com.graduation.enterprisemanagement.training.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tr_instructor")
public class TrInstructor {
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 对应 hr_employee.id
     */
    private Long employeeId;

    private String name;

    private String phone;

    private String email;
}
