package com.graduation.enterprisemanagement.training.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.graduation.enterprisemanagement.training.entity.TrInstructor;
import com.graduation.enterprisemanagement.training.mapper.TrInstructorMapper;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class TrInstructorController {

    private final TrInstructorMapper instructorMapper;

    public TrInstructorController(TrInstructorMapper instructorMapper) {
        this.instructorMapper = instructorMapper;
    }

    /** 列表：GET /api/instructors?keyword= */
    @GetMapping
    public List<TrInstructor> list(@RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<TrInstructor> qw = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyword)) {
            qw.and(w -> w.like(TrInstructor::getName, keyword)
                    .or().like(TrInstructor::getPhone, keyword)
                    .or().like(TrInstructor::getEmail, keyword));
        }

        qw.orderByDesc(TrInstructor::getId);
        return instructorMapper.selectList(qw);
    }

    /** 详情：GET /api/instructors/{id}（可选，用不到也没事） */
    @GetMapping("/{id}")
    public TrInstructor detail(@PathVariable Long id) {
        return instructorMapper.selectById(id);
    }

    /** 新增：POST /api/instructors */
    @PostMapping
    public Long create(@RequestBody TrInstructor body) {
        body.setId(null); // 自增更稳
        instructorMapper.insert(body);
        return body.getId();
    }

    /** 修改：PUT /api/instructors/{id} */
    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody TrInstructor body) {
        body.setId(id);
        return instructorMapper.updateById(body) > 0;
    }

    /** 删除：DELETE /api/instructors/{id} */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return instructorMapper.deleteById(id) > 0;
    }
}