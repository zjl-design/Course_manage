package com.graduation.enterprisemanagement.hr.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.graduation.enterprisemanagement.hr.entity.HrDepartment;
import com.graduation.enterprisemanagement.hr.mapper.HrDepartmentMapper;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/hr/departments")
public class HrDepartmentController {

    private final HrDepartmentMapper departmentMapper;

    public HrDepartmentController(HrDepartmentMapper departmentMapper) {
        this.departmentMapper = departmentMapper;
    }

    /** 部门树：GET /api/hr/departments/tree?status=1 */
    @GetMapping("/tree")
    public List<Map<String, Object>> tree(@RequestParam(required = false) Integer status) {
        LambdaQueryWrapper<HrDepartment> qw = new LambdaQueryWrapper<>();
        if (status != null) qw.eq(HrDepartment::getStatus, status);
        qw.orderByAsc(HrDepartment::getSortNo).orderByAsc(HrDepartment::getId);

        List<HrDepartment> list = departmentMapper.selectList(qw);

        Map<Long, Map<String, Object>> nodeMap = new LinkedHashMap<>();
        for (HrDepartment d : list) {
            Map<String, Object> node = new LinkedHashMap<>();
            node.put("id", d.getId());
            node.put("parentId", d.getParentId());
            node.put("name", d.getName());
            node.put("sortNo", d.getSortNo());
            node.put("status", d.getStatus());
            node.put("children", new ArrayList<>());
            nodeMap.put(d.getId(), node);
        }

        List<Map<String, Object>> roots = new ArrayList<>();
        for (Map<String, Object> node : nodeMap.values()) {
            Long parentId = (Long) node.get("parentId");
            if (parentId == null) {
                roots.add(node);
            } else {
                Map<String, Object> parent = nodeMap.get(parentId);
                if (parent == null) roots.add(node);
                else ((List<Map<String, Object>>) parent.get("children")).add(node);
            }
        }
        return roots;
    }

    @PostMapping
    public Long create(@RequestBody HrDepartment body) {
        departmentMapper.insert(body);
        return body.getId();
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody HrDepartment body) {
        body.setId(id);
        return departmentMapper.updateById(body) > 0;
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return departmentMapper.deleteById(id) > 0;
    }
}
