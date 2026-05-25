package com.graduation.enterprisemanagement.training.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.graduation.enterprisemanagement.training.dto.CourseSaveDTO;
import com.graduation.enterprisemanagement.training.entity.TrCourse;
import com.graduation.enterprisemanagement.training.mapper.TrCourseMapper;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class TrCourseController {

    private final TrCourseMapper courseMapper;

    public TrCourseController(TrCourseMapper courseMapper) {
        this.courseMapper = courseMapper;
    }

    /**
     * 列表 + 分页 + 筛选
     * GET /api/courses?page=1&size=10&title=xx&status=NOT_STARTED&mode=OFFLINE&categoryId=1
     */
    @GetMapping
    public Page<TrCourse> page(
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String mode,
            @RequestParam(required = false) Long categoryId
    ) {
        LambdaQueryWrapper<TrCourse> qw = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(title)) {
            qw.like(TrCourse::getTitle, title);
        }
        if (StringUtils.hasText(status)) {
            qw.eq(TrCourse::getStatus, status);
        }
        if (StringUtils.hasText(mode)) {
            qw.eq(TrCourse::getMode, mode);
        }
        if (categoryId != null) {
            qw.eq(TrCourse::getCategoryId, categoryId);
        }

        qw.orderByDesc(TrCourse::getCreatedAt);

        return courseMapper.selectPage(new Page<>(page, size), qw);
    }

    /** 查询详情 */
    @GetMapping("/{id}")
    public TrCourse detail(@PathVariable Long id) {
        return courseMapper.selectById(id);
    }

    /** 新增 */
    @PostMapping
    public Long create(@RequestBody CourseSaveDTO dto) {
        TrCourse c = new TrCourse();
        c.setTitle(dto.getTitle());
        c.setCategoryId(dto.getCategoryId());
        c.setInstructorId(dto.getInstructorId());
        c.setMode(dto.getMode());
        c.setLocation(dto.getLocation());
        c.setContent(dto.getContent());
        c.setStartTime(dto.getStartTime());
        c.setEndTime(dto.getEndTime());
        c.setCapacity(dto.getCapacity());
        c.setStatus(dto.getStatus());

        courseMapper.insert(c);
        return c.getId();
    }

    /** 修改 */
    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody CourseSaveDTO dto) {
        TrCourse c = courseMapper.selectById(id);
        if (c == null) return false;

        c.setTitle(dto.getTitle());
        c.setCategoryId(dto.getCategoryId());
        c.setInstructorId(dto.getInstructorId());
        c.setMode(dto.getMode());
        c.setLocation(dto.getLocation());
        c.setContent(dto.getContent());
        c.setStartTime(dto.getStartTime());
        c.setEndTime(dto.getEndTime());
        c.setCapacity(dto.getCapacity());
        c.setStatus(dto.getStatus());

        return courseMapper.updateById(c) > 0;
    }

    /** 删除 */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return courseMapper.deleteById(id) > 0;
    }
}
