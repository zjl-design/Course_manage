package com.graduation.enterprisemanagement.hr.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.graduation.enterprisemanagement.hr.entity.HrPosition;
import com.graduation.enterprisemanagement.hr.mapper.HrPositionMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hr/positions")
public class HrPositionController {

    private final HrPositionMapper positionMapper;

    public HrPositionController(HrPositionMapper positionMapper) {
        this.positionMapper = positionMapper;
    }

    @GetMapping
    public List<HrPosition> list(@RequestParam(required = false) Integer status) {
        LambdaQueryWrapper<HrPosition> qw = new LambdaQueryWrapper<>();
        if (status != null) qw.eq(HrPosition::getStatus, status);
        qw.orderByDesc(HrPosition::getCreatedAt);
        return positionMapper.selectList(qw);
    }

    @PostMapping
    public Long create(@RequestBody HrPosition body) {
        positionMapper.insert(body);
        return body.getId();
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody HrPosition body) {
        body.setId(id);
        return positionMapper.updateById(body) > 0;
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return positionMapper.deleteById(id) > 0;
    }
}
