package com.graduation.enterprisemanagement.hr.service;

import com.graduation.enterprisemanagement.hr.entity.HrEmployee;
import com.graduation.enterprisemanagement.hr.entity.HrEmployeeStatusLog;
import com.graduation.enterprisemanagement.hr.mapper.HrEmployeeMapper;
import com.graduation.enterprisemanagement.hr.mapper.HrEmployeeStatusLogMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@Transactional
public class HrEmployeeService {

    private final HrEmployeeMapper employeeMapper;
    private final HrEmployeeStatusLogMapper logMapper;

    public HrEmployeeService(HrEmployeeMapper employeeMapper,
                             HrEmployeeStatusLogMapper logMapper) {
        this.employeeMapper = employeeMapper;
        this.logMapper = logMapper;
    }

    public boolean changeStatus(Long employeeId, String newStatus, String reason) {
        HrEmployee emp = employeeMapper.selectById(employeeId);
        if (emp == null) return false;

        String old = emp.getStatus();
        if (newStatus.equals(old)) return true;

        emp.setStatus(newStatus);
        employeeMapper.updateById(emp);

        HrEmployeeStatusLog log = new HrEmployeeStatusLog();
        log.setEmployeeId(employeeId);
        log.setOldStatus(old);
        log.setNewStatus(newStatus);
        log.setChangeReason(reason);
        logMapper.insert(log);

        return true;
    }
}