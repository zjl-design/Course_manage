package com.graduation.enterprisemanagement.hr.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.graduation.enterprisemanagement.hr.entity.HrEmployee;
import com.graduation.enterprisemanagement.hr.mapper.HrEmployeeMapper;
import com.graduation.enterprisemanagement.hr.service.HrEmployeeProfileService;
import com.graduation.enterprisemanagement.hr.vo.HrEmployeeProfileVO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hr/employees")
public class HrEmployeeController {

    private final HrEmployeeMapper employeeMapper;
    private final HrEmployeeProfileService employeeProfileService;

    public HrEmployeeController(HrEmployeeMapper employeeMapper,
                                HrEmployeeProfileService employeeProfileService) {
        this.employeeMapper = employeeMapper;
        this.employeeProfileService = employeeProfileService;
    }

    @GetMapping
    public Page<HrEmployee> page(
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long deptId,
            @RequestParam(required = false) Long positionId,
            @RequestParam(required = false) String status
    ) {
        LambdaQueryWrapper<HrEmployee> qw = new LambdaQueryWrapper<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            qw.and(w -> w.like(HrEmployee::getName, keyword)
                    .or().like(HrEmployee::getPhone, keyword)
                    .or().like(HrEmployee::getEmpNo, keyword));
        }
        if (deptId != null) qw.eq(HrEmployee::getDeptId, deptId);
        if (positionId != null) qw.eq(HrEmployee::getPositionId, positionId);
        if (status != null && !status.trim().isEmpty()) qw.eq(HrEmployee::getStatus, status);

        qw.orderByDesc(HrEmployee::getCreatedAt);

        return employeeMapper.selectPage(new Page<>(page, size), qw);
    }

    /** 原始详情 */
    @GetMapping("/{id}")
    public HrEmployee detail(@PathVariable Long id) {
        return employeeMapper.selectById(id);
    }

    /** 人事档案详情 */
    @GetMapping("/{id}/profile")
    public HrEmployeeProfileVO profile(@PathVariable Long id) {
        return employeeProfileService.getProfile(id);
    }

    @PostMapping
    public Long create(@RequestBody HrEmployee body) {
        employeeMapper.insert(body);
        return body.getId();
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody HrEmployee body) {
        HrEmployee db = employeeMapper.selectById(id);
        if (db == null) return false;

        db.setEmpNo(body.getEmpNo());
        db.setName(body.getName());
        db.setPhone(body.getPhone());
        db.setEmail(body.getEmail());
        db.setDeptId(body.getDeptId());
        db.setPositionId(body.getPositionId());
        db.setHireDate(body.getHireDate());
        db.setRemark(body.getRemark());

        return employeeMapper.updateById(db) > 0;
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return employeeMapper.deleteById(id) > 0;
    }
}