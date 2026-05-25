package com.graduation.enterprisemanagement.training.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.graduation.enterprisemanagement.training.entity.TrRecord;
import com.graduation.enterprisemanagement.training.mapper.TrRecordMapper;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/records")
public class TrRecordController {

    private final TrRecordMapper recordMapper;

    public TrRecordController(TrRecordMapper recordMapper) {
        this.recordMapper = recordMapper;
    }

    /** 列表分页 + 筛选：GET /api/records?page=1&size=10&courseId=&employeeId=&attendance=&result=&from=&to= */
    @GetMapping
    public Page<TrRecord> page(
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) String attendance,
            @RequestParam(required = false) String result,
            @RequestParam(required = false) LocalDateTime from,
            @RequestParam(required = false) LocalDateTime to
    ) {
        LambdaQueryWrapper<TrRecord> qw = new LambdaQueryWrapper<>();

        if (courseId != null) qw.eq(TrRecord::getCourseId, courseId);
        if (employeeId != null) qw.eq(TrRecord::getEmployeeId, employeeId);
        if (StringUtils.hasText(attendance)) qw.eq(TrRecord::getAttendance, attendance);
        if (StringUtils.hasText(result)) qw.eq(TrRecord::getResult, result);

        if (from != null) qw.ge(TrRecord::getRecordedAt, from);
        if (to != null) qw.le(TrRecord::getRecordedAt, to);

        qw.orderByDesc(TrRecord::getRecordedAt).orderByDesc(TrRecord::getId);

        return recordMapper.selectPage(new Page<>(page, size), qw);
    }

    /** 员工端：只查我的记录（你前端传 employeeId 即可）GET /api/records/my?employeeId=xx&page=1&size=10 */
    @GetMapping("/my")
    public Page<TrRecord> my(
            @RequestParam Long employeeId,
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) String result,
            @RequestParam(required = false) LocalDateTime from,
            @RequestParam(required = false) LocalDateTime to
    ) {
        LambdaQueryWrapper<TrRecord> qw = new LambdaQueryWrapper<>();
        qw.eq(TrRecord::getEmployeeId, employeeId);

        if (courseId != null) qw.eq(TrRecord::getCourseId, courseId);
        if (StringUtils.hasText(result)) qw.eq(TrRecord::getResult, result);
        if (from != null) qw.ge(TrRecord::getRecordedAt, from);
        if (to != null) qw.le(TrRecord::getRecordedAt, to);

        qw.orderByDesc(TrRecord::getRecordedAt).orderByDesc(TrRecord::getId);

        return recordMapper.selectPage(new Page<>(page, size), qw);
    }

    /** 详情：GET /api/records/{id} */
    @GetMapping("/{id}")
    public TrRecord detail(@PathVariable Long id) {
        return recordMapper.selectById(id);
    }

    /** 新增：POST /api/records （courseId + employeeId 唯一） */
    @PostMapping
    public boolean create(@RequestBody TrRecord body) {
        if (body.getCourseId() == null || body.getEmployeeId() == null) return false;

        if (!checkScore(body.getScore())) return false;

        // 防止唯一键冲突：先查一下
        Long cnt = recordMapper.selectCount(new LambdaQueryWrapper<TrRecord>()
                .eq(TrRecord::getCourseId, body.getCourseId())
                .eq(TrRecord::getEmployeeId, body.getEmployeeId())
        );
        if (cnt != null && cnt > 0) return false;

        // 默认值兜底
        if (!StringUtils.hasText(body.getAttendance())) body.setAttendance("PRESENT");
        if (body.getRecordedAt() == null) body.setRecordedAt(LocalDateTime.now());

        return recordMapper.insert(body) > 0;
    }

    /** 修改：PUT /api/records/{id} */
    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody TrRecord body) {
        TrRecord db = recordMapper.selectById(id);
        if (db == null) return false;

        if (!checkScore(body.getScore())) return false;

        // 允许改这些字段（不改 courseId/employeeId，避免破坏唯一约束）
        db.setAttendance(body.getAttendance());
        db.setScore(body.getScore());
        db.setResult(body.getResult());
        db.setEvaluation(body.getEvaluation());
        db.setRecordedAt(body.getRecordedAt() != null ? body.getRecordedAt() : db.getRecordedAt());

        return recordMapper.updateById(db) > 0;
    }

    /** 删除：DELETE /api/records/{id} */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return recordMapper.deleteById(id) > 0;
    }

    /** score 允许 null；不为 null 时限制 0-100 */
    private boolean checkScore(BigDecimal score) {
        if (score == null) return true;
        return score.compareTo(BigDecimal.ZERO) >= 0 && score.compareTo(new BigDecimal("100")) <= 0;
    }
}