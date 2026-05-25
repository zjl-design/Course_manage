package com.graduation.enterprisemanagement.hr.service;

import com.graduation.enterprisemanagement.hr.mapper.HrDepartmentMapper;
import com.graduation.enterprisemanagement.hr.mapper.HrEmployeeMapper;
import com.graduation.enterprisemanagement.hr.mapper.HrPositionMapper;
import com.graduation.enterprisemanagement.hr.vo.export.DepartmentExportVO;
import com.graduation.enterprisemanagement.hr.vo.export.EmployeeExportVO;
import com.graduation.enterprisemanagement.hr.vo.export.PositionExportVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HrExportService {

    private final HrEmployeeMapper employeeMapper;
    private final HrDepartmentMapper departmentMapper;
    private final HrPositionMapper positionMapper;

    public HrExportService(HrEmployeeMapper employeeMapper,
                           HrDepartmentMapper departmentMapper,
                           HrPositionMapper positionMapper) {
        this.employeeMapper = employeeMapper;
        this.departmentMapper = departmentMapper;
        this.positionMapper = positionMapper;
    }

    public List<EmployeeExportVO> exportEmployee() {
        return employeeMapper.exportEmployee();
    }

    public List<DepartmentExportVO> exportDepartment() {
        return departmentMapper.exportDepartment();
    }

    public List<PositionExportVO> exportPosition() {
        return positionMapper.exportPosition();
    }
}