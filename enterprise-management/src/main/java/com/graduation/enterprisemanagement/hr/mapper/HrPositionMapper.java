package com.graduation.enterprisemanagement.hr.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.graduation.enterprisemanagement.hr.entity.HrPosition;
import com.graduation.enterprisemanagement.hr.vo.export.PositionExportVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HrPositionMapper extends BaseMapper<HrPosition> {
    @Select("""
SELECT
    id,
    name,
    description,
    status
FROM hr_position
ORDER BY id
""")
    List<PositionExportVO> exportPosition();
}
