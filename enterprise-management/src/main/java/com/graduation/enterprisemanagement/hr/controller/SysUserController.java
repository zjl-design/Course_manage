package com.graduation.enterprisemanagement.hr.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.graduation.enterprisemanagement.hr.entity.SysUser;
import com.graduation.enterprisemanagement.hr.service.SysUserService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/hr/users")
public class SysUserController {

    private final SysUserService userService;

    public SysUserController(SysUserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public Page<SysUser> page(
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer enabled
    ) {
        Page<SysUser> p = userService.page(page, size, keyword, enabled);
        p.getRecords().forEach(u -> u.setPasswordHash(null));
        return p;
    }

    @GetMapping("/{id}")
    public SysUser detail(@PathVariable Long id) {
        return userService.detail(id);
    }

    @PostMapping
    public Long create(@RequestBody SysUser body) {
        return userService.create(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysUser body) {
        return userService.update(id, body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return userService.delete(id);
    }

    @PutMapping("/{id}/enabled")
    public boolean changeEnabled(@PathVariable Long id, @RequestParam Integer enabled) {
        return userService.changeEnabled(id, enabled);
    }

    @PutMapping("/{id}/password")
    public boolean resetPassword(@PathVariable Long id, @RequestParam String password) {
        return userService.resetPassword(id, password);
    }

    /** 查询用户当前角色 */
    @GetMapping("/{id}/role")
    public Map<String, Object> getUserRole(@PathVariable Long id) {
        return userService.getUserRole(id);
    }

    /** 设置用户角色 */
    @PutMapping("/{id}/role")
    public boolean setUserRole(@PathVariable Long id, @RequestParam Long roleId) {
        return userService.setUserRole(id, roleId);
    }
}