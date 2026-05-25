package com.graduation.enterprisemanagement.hr.controller;

import com.alibaba.excel.EasyExcel;
import com.graduation.enterprisemanagement.hr.service.HrExportService;
import com.graduation.enterprisemanagement.hr.vo.export.DepartmentExportVO;
import com.graduation.enterprisemanagement.hr.vo.export.EmployeeExportVO;
import com.graduation.enterprisemanagement.hr.vo.export.PositionExportVO;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/hr/export")
public class HrExportController {

    private final HrExportService service;

    public HrExportController(HrExportService service) {
        this.service = service;
    }

    private void setHeader(HttpServletResponse response, String fileName) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");

        String name = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        response.setHeader("Content-Disposition",
                "attachment;filename*=utf-8''" + name + ".xlsx");
    }

    @GetMapping("/employee")
    public void exportEmployee(HttpServletResponse response) throws IOException {
        setHeader(response, "员工信息");
        EasyExcel.write(response.getOutputStream(), EmployeeExportVO.class)
                .sheet("员工")
                .doWrite(service.exportEmployee());
    }

    @GetMapping("/department")
    public void exportDepartment(HttpServletResponse response) throws IOException {
        setHeader(response, "部门信息");
        EasyExcel.write(response.getOutputStream(), DepartmentExportVO.class)
                .sheet("部门")
                .doWrite(service.exportDepartment());
    }

    @GetMapping("/position")
    public void exportPosition(HttpServletResponse response) throws IOException {
        setHeader(response, "岗位信息");
        EasyExcel.write(response.getOutputStream(), PositionExportVO.class)
                .sheet("岗位")
                .doWrite(service.exportPosition());
    }
}