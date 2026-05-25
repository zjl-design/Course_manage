package com.graduation.enterprisemanagement.hr.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.graduation.enterprisemanagement.hr.entity.HrEmployee;
import com.graduation.enterprisemanagement.hr.vo.export.EmployeeExportVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HrEmployeeMapper extends BaseMapper<HrEmployee> {
    @Select("""
SELECT
    e.emp_no AS empNo,
    e.name,
    e.phone,
    e.email,
    d.name AS deptName,
    p.name AS positionName,
    e.status,
    e.hire_date AS hireDate
FROM hr_employee e
LEFT JOIN hr_department d ON e.dept_id = d.id
LEFT JOIN hr_position p ON e.position_id = p.id
ORDER BY e.id DESC
""")
    List<EmployeeExportVO> exportEmployee();
}
