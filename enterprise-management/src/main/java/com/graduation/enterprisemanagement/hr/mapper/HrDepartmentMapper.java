package com.graduation.enterprisemanagement.hr.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.graduation.enterprisemanagement.hr.entity.HrDepartment;
import com.graduation.enterprisemanagement.hr.vo.export.DepartmentExportVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HrDepartmentMapper extends BaseMapper<HrDepartment> {
    @Select("""
SELECT
    id,
    name,
    parent_id AS parentId,
    status
FROM hr_department
ORDER BY id
""")
    List<DepartmentExportVO> exportDepartment();
}
