package com.graduation.enterprisemanagement.hr.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.graduation.enterprisemanagement.auth.entity.SysRole;
import com.graduation.enterprisemanagement.auth.entity.SysUserRole;
import com.graduation.enterprisemanagement.auth.mapper.SysRoleMapper;
import com.graduation.enterprisemanagement.auth.mapper.SysUserRoleMapper;
import com.graduation.enterprisemanagement.hr.entity.SysUser;
import com.graduation.enterprisemanagement.hr.mapper.SysUserMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@Transactional
public class SysUserService {

    private final SysUserMapper userMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysRoleMapper roleMapper;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public SysUserService(SysUserMapper userMapper,
                          SysUserRoleMapper userRoleMapper,
                          SysRoleMapper roleMapper) {
        this.userMapper = userMapper;
        this.userRoleMapper = userRoleMapper;
        this.roleMapper = roleMapper;
    }

    public Page<SysUser> page(long page, long size, String keyword, Integer enabled) {
        LambdaQueryWrapper<SysUser> qw = new LambdaQueryWrapper<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            qw.like(SysUser::getUsername, keyword);
        }
        if (enabled != null) {
            qw.eq(SysUser::getEnabled, enabled);
        }

        qw.orderByDesc(SysUser::getCreatedAt);
        return userMapper.selectPage(new Page<>(page, size), qw);
    }

    public SysUser detail(Long id) {
        SysUser u = userMapper.selectById(id);
        if (u != null) u.setPasswordHash(null);
        return u;
    }

    public Long create(SysUser body) {
        if (body.getUsername() == null || body.getUsername().trim().isEmpty()) return null;
        if (body.getPasswordHash() == null || body.getPasswordHash().trim().isEmpty()) return null;

        boolean exists = userMapper.selectCount(
                new LambdaQueryWrapper<SysUser>()
                        .eq(SysUser::getUsername, body.getUsername().trim())
        ) > 0;
        if (exists) return null;

        body.setUsername(body.getUsername().trim());
        body.setPasswordHash(encoder.encode(body.getPasswordHash()));
        if (body.getEnabled() == null) body.setEnabled(1);

        userMapper.insert(body);
        return body.getId();
    }

    public boolean update(Long id, SysUser body) {
        SysUser db = userMapper.selectById(id);
        if (db == null) return false;

        if (body.getUsername() != null && !body.getUsername().trim().isEmpty()) {
            String newUsername = body.getUsername().trim();
            boolean exists = userMapper.selectCount(
                    new LambdaQueryWrapper<SysUser>()
                            .eq(SysUser::getUsername, newUsername)
                            .ne(SysUser::getId, id)
            ) > 0;
            if (exists) return false;

            db.setUsername(newUsername);
        }

        db.setEmployeeId(body.getEmployeeId());
        if (body.getEnabled() != null) db.setEnabled(body.getEnabled());

        return userMapper.updateById(db) > 0;
    }

    public boolean delete(Long id) {
        // 先删用户角色关联
        userRoleMapper.delete(
                new LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getUserId, id)
        );
        return userMapper.deleteById(id) > 0;
    }

    public boolean changeEnabled(Long id, Integer enabled) {
        SysUser db = userMapper.selectById(id);
        if (db == null) return false;
        db.setEnabled(enabled);
        return userMapper.updateById(db) > 0;
    }

    public boolean resetPassword(Long id, String newPassword) {
        if (newPassword == null || newPassword.trim().isEmpty()) return false;
        SysUser db = userMapper.selectById(id);
        if (db == null) return false;
        db.setPasswordHash(encoder.encode(newPassword));
        return userMapper.updateById(db) > 0;
    }

    /** 查询某用户当前角色 */
    public Map<String, Object> getUserRole(Long userId) {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("userId", userId);
        res.put("roleId", null);
        res.put("roleCode", null);
        res.put("roleName", null);

        SysUserRole ur = userRoleMapper.selectOne(
                new LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getUserId, userId)
                        .last("limit 1")
        );

        if (ur == null) {
            return res;
        }

        SysRole role = roleMapper.selectById(ur.getRoleId());
        if (role != null) {
            res.put("roleId", role.getId());
            res.put("roleCode", role.getCode());
            res.put("roleName", role.getName());
        }
        return res;
    }

    /** 设置用户角色：一人一个角色 */
    public boolean setUserRole(Long userId, Long roleId) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) return false;

        SysRole role = roleMapper.selectById(roleId);
        if (role == null) return false;

        // 先删旧角色
        userRoleMapper.delete(
                new LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getUserId, userId)
        );

        // 再绑新角色
        SysUserRole ur = new SysUserRole();
        ur.setUserId(userId);
        ur.setRoleId(roleId);

        return userRoleMapper.insert(ur) > 0;
    }
}