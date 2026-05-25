package com.graduation.enterprisemanagement.training.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.graduation.enterprisemanagement.training.entity.TrCourse;
import com.graduation.enterprisemanagement.training.vo.CourseEnrollmentStatVO;
import com.graduation.enterprisemanagement.training.vo.CoursePassRateStatVO;
import com.graduation.enterprisemanagement.training.vo.export.CourseExportVO;
import com.graduation.enterprisemanagement.training.vo.export.EnrollmentExportVO;
import com.graduation.enterprisemanagement.training.vo.export.RecordExportVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TrCourseMapper extends BaseMapper<TrCourse> {

    /**
     * 培训报名人数统计
     */
    @Select("""
        SELECT
            c.id AS courseId,
            c.title AS courseTitle,
            COUNT(e.id) AS enrolledCount
        FROM tr_course c
        LEFT JOIN tr_enrollment e
            ON c.id = e.course_id
           AND e.status = 'ENROLLED'
        GROUP BY c.id, c.title
        ORDER BY c.id DESC
        """)
    List<CourseEnrollmentStatVO> statEnrollment();

    /**
     * 培训通过率统计
     */
    @Select("""
        SELECT
            c.id AS courseId,
            c.title AS courseTitle,
            IFNULL(COUNT(r.id), 0) AS totalCount,
            IFNULL(SUM(CASE WHEN r.result = 'PASS' THEN 1 ELSE 0 END), 0) AS passCount,
            IFNULL(
                ROUND(
                    IF(
                        COUNT(r.id) = 0,
                        0,
                        SUM(CASE WHEN r.result = 'PASS' THEN 1 ELSE 0 END) * 100.0 / COUNT(r.id)
                    ),
                    2
                ),
                0
            ) AS passRate
        FROM tr_course c
        LEFT JOIN tr_record r
            ON c.id = r.course_id
        GROUP BY c.id, c.title
        ORDER BY c.id DESC
        """)
    List<CoursePassRateStatVO> statPassRate();

    /**
     * 导出培训报名名单
     */
    @Select("""
        SELECT
            c.id AS courseId,
            c.title AS courseTitle,
            e.employee_id AS employeeId,
            emp.name AS employeeName,
            e.enrolled_at AS enrolledAt,
            e.status AS status
        FROM tr_enrollment e
        LEFT JOIN tr_course c
            ON e.course_id = c.id
        LEFT JOIN hr_employee emp
            ON e.employee_id = emp.id
        ORDER BY e.enrolled_at DESC, e.id DESC
        """)
    List<EnrollmentExportVO> exportEnrollment();

    /**
     * 导出培训考核结果
     */
    @Select("""
        SELECT
            c.title AS courseTitle,
            emp.name AS employeeName,
            r.attendance AS attendance,
            r.score AS score,
            r.result AS result,
            r.evaluation AS evaluation,
            r.recorded_at AS recordedAt
        FROM tr_record r
        LEFT JOIN tr_course c
            ON r.course_id = c.id
        LEFT JOIN hr_employee emp
            ON r.employee_id = emp.id
        ORDER BY r.recorded_at DESC, r.id DESC
        """)
    List<RecordExportVO> exportRecord();

    /**
     * 导出培训课程信息
     */
    @Select("""
        SELECT
            c.id AS id,
            c.title AS title,
            c.mode AS mode,
            c.location AS location,
            c.start_time AS startTime,
            c.end_time AS endTime,
            c.capacity AS capacity,
            c.status AS status
        FROM tr_course c
        ORDER BY c.id DESC
        """)
    List<CourseExportVO> exportCourse();
}