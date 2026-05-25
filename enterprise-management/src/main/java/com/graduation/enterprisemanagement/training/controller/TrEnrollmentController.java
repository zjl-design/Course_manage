package com.graduation.enterprisemanagement.training.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.graduation.enterprisemanagement.training.entity.TrEnrollment;
import com.graduation.enterprisemanagement.training.mapper.TrEnrollmentMapper;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class TrEnrollmentController {

    private final TrEnrollmentMapper enrollmentMapper;

    public TrEnrollmentController(TrEnrollmentMapper enrollmentMapper) {
        this.enrollmentMapper = enrollmentMapper;
    }

    /**
     * 列表分页：GET /api/enrollments?page=1&size=10&courseId=&employeeId=&status=
     */
    @GetMapping
    public Page<TrEnrollment> page(
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) String status
    ) {
        LambdaQueryWrapper<TrEnrollment> qw = new LambdaQueryWrapper<>();
        if (courseId != null) qw.eq(TrEnrollment::getCourseId, courseId);
        if (employeeId != null) qw.eq(TrEnrollment::getEmployeeId, employeeId);
        if (StringUtils.hasText(status)) qw.eq(TrEnrollment::getStatus, status);

        qw.orderByDesc(TrEnrollment::getEnrolledAt).orderByDesc(TrEnrollment::getId);

        return enrollmentMapper.selectPage(new Page<>(page, size), qw);
    }

    /** 详情：GET /api/enrollments/{id}（可选） */
    @GetMapping("/{id}")
    public TrEnrollment detail(@PathVariable Long id) {
        return enrollmentMapper.selectById(id);
    }

    /** 新增报名：POST /api/enrollments  body: {courseId, employeeId, status?} */
    @PostMapping
    public Long create(@RequestBody TrEnrollment body) {
        body.setId(null);
        // enrolled_at 让数据库默认填充即可，这里不强行赋值
        if (!StringUtils.hasText(body.getStatus())) body.setStatus("ENROLLED");
        enrollmentMapper.insert(body);
        return body.getId();
    }

    /** 修改：PUT /api/enrollments/{id}（一般只改 status） */
    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody TrEnrollment body) {
        TrEnrollment db = enrollmentMapper.selectById(id);
        if (db == null) return false;

        // 这里按最安全的方式：只允许改 status（避免改 courseId/employeeId 触发唯一约束）
        if (StringUtils.hasText(body.getStatus())) {
            db.setStatus(body.getStatus());
        }

        return enrollmentMapper.updateById(db) > 0;
    }

    /** 删除：DELETE /api/enrollments/{id} */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return enrollmentMapper.deleteById(id) > 0;
    }
}