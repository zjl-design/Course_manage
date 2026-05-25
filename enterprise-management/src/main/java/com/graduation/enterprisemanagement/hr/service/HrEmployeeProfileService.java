package com.graduation.enterprisemanagement.hr.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.graduation.enterprisemanagement.hr.entity.HrDepartment;
import com.graduation.enterprisemanagement.hr.entity.HrEmployee;
import com.graduation.enterprisemanagement.hr.entity.HrEmployeeStatusLog;
import com.graduation.enterprisemanagement.hr.entity.HrPosition;
import com.graduation.enterprisemanagement.hr.mapper.HrDepartmentMapper;
import com.graduation.enterprisemanagement.hr.mapper.HrEmployeeMapper;
import com.graduation.enterprisemanagement.hr.mapper.HrEmployeeStatusLogMapper;
import com.graduation.enterprisemanagement.hr.mapper.HrPositionMapper;
import com.graduation.enterprisemanagement.hr.vo.HrEmployeeProfileVO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HrEmployeeProfileService {

    private final HrEmployeeMapper employeeMapper;
    private final HrDepartmentMapper departmentMapper;
    private final HrPositionMapper positionMapper;
    private final HrEmployeeStatusLogMapper statusLogMapper;

    public HrEmployeeProfileService(HrEmployeeMapper employeeMapper,
                                    HrDepartmentMapper departmentMapper,
                                    HrPositionMapper positionMapper,
                                    HrEmployeeStatusLogMapper statusLogMapper) {
        this.employeeMapper = employeeMapper;
        this.departmentMapper = departmentMapper;
        this.positionMapper = positionMapper;
        this.statusLogMapper = statusLogMapper;
    }

    public HrEmployeeProfileVO getProfile(Long id) {
        HrEmployee emp = employeeMapper.selectById(id);
        if (emp == null) return null;

        HrEmployeeProfileVO vo = new HrEmployeeProfileVO();
        vo.setId(emp.getId());
        vo.setEmpNo(emp.getEmpNo());
        vo.setName(emp.getName());
        vo.setPhone(emp.getPhone());
        vo.setEmail(emp.getEmail());
        vo.setDeptId(emp.getDeptId());
        vo.setPositionId(emp.getPositionId());
        vo.setHireDate(emp.getHireDate());
        vo.setStatus(emp.getStatus());
        vo.setRemark(emp.getRemark());
        vo.setCreatedAt(emp.getCreatedAt());
        vo.setUpdatedAt(emp.getUpdatedAt());

        if (emp.getDeptId() != null) {
            HrDepartment dept = departmentMapper.selectById(emp.getDeptId());
            if (dept != null) {
                vo.setDeptName(dept.getName());
            }
        }

        if (emp.getPositionId() != null) {
            HrPosition position = positionMapper.selectById(emp.getPositionId());
            if (position != null) {
                vo.setPositionName(position.getName());
            }
        }

        List<HrEmployeeStatusLog> logs = statusLogMapper.selectList(
                new LambdaQueryWrapper<HrEmployeeStatusLog>()
                        .eq(HrEmployeeStatusLog::getEmployeeId, id)
                        .orderByDesc(HrEmployeeStatusLog::getChangedAt)
                        .orderByDesc(HrEmployeeStatusLog::getId)
        );

        List<HrEmployeeProfileVO.StatusLogItem> items = new ArrayList<>();
        for (HrEmployeeStatusLog log : logs) {
            HrEmployeeProfileVO.StatusLogItem item = new HrEmployeeProfileVO.StatusLogItem();
            item.setId(log.getId());
            item.setOldStatus(log.getOldStatus());
            item.setNewStatus(log.getNewStatus());
            item.setChangeReason(log.getChangeReason());
            item.setChangedAt(log.getChangedAt());
            items.add(item);
        }
        vo.setStatusLogs(items);

        return vo;
    }
}