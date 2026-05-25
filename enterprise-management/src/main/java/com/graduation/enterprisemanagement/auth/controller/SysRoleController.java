package com.graduation.enterprisemanagement.auth.controller;

import com.graduation.enterprisemanagement.auth.entity.SysRole;
import com.graduation.enterprisemanagement.auth.service.SysRoleService;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hr/roles")
public class SysRoleController {

    private final SysRoleService roleService;

    public SysRoleController(SysRoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public List<SysRole> list() {
        return roleService.list();
    }

    @GetMapping("/{id}")
    public SysRole detail(@PathVariable Long id) {
        return roleService.detail(id);
    }

    @PostMapping
    public Long create(@RequestBody SysRole body) {
        return roleService.create(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysRole body) {
        return roleService.update(id, body);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        boolean ok = roleService.delete(id);

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("ok", ok);
        if (!ok) {
            res.put("message", "删除失败，可能该角色已绑定用户");
        }
        return res;
    }
}