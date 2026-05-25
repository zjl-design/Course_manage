package com.graduation.enterprisemanagement.training.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.graduation.enterprisemanagement.training.entity.TrCategory;
import com.graduation.enterprisemanagement.training.mapper.TrCategoryMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class TrCategoryController {

    private final TrCategoryMapper categoryMapper;

    public TrCategoryController(TrCategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    /** 列表：GET /api/categories?keyword= */
    @GetMapping
    public List<TrCategory> list(@RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<TrCategory> qw = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            qw.like(TrCategory::getName, keyword).or().like(TrCategory::getDescription, keyword);
        }
        qw.orderByDesc(TrCategory::getId);
        return categoryMapper.selectList(qw);
    }

    /** 新增：POST /api/categories */
    @PostMapping
    public Long create(@RequestBody TrCategory body) {
        body.setId(null); // 自增更稳，防止前端误传
        categoryMapper.insert(body);
        return body.getId();
    }

    /** 修改：PUT /api/categories/{id} */
    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody TrCategory body) {
        body.setId(id);
        return categoryMapper.updateById(body) > 0;
    }

    /** 删除：DELETE /api/categories/{id} */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return categoryMapper.deleteById(id) > 0;
    }
}