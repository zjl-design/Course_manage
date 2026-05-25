package com.graduation.enterprisemanagement.auth.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.graduation.enterprisemanagement.auth.entity.SysRole;
import com.graduation.enterprisemanagement.auth.entity.SysUserRole;
import com.graduation.enterprisemanagement.auth.mapper.SysRoleMapper;
import com.graduation.enterprisemanagement.auth.mapper.SysUserRoleMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SysRoleService {

    private final SysRoleMapper roleMapper;
    private final SysUserRoleMapper userRoleMapper;

    public SysRoleService(SysRoleMapper roleMapper,
                          SysUserRoleMapper userRoleMapper) {
        this.roleMapper = roleMapper;
        this.userRoleMapper = userRoleMapper;
    }

    public List<SysRole> list() {
        return roleMapper.selectList(
                new LambdaQueryWrapper<SysRole>()
                        .orderByAsc(SysRole::getId)
        );
    }

    public SysRole detail(Long id) {
        return roleMapper.selectById(id);
    }

    public Long create(SysRole body) {
        if (body == null) return null;
        if (body.getCode() == null || body.getCode().trim().isEmpty()) return null;
        if (body.getName() == null || body.getName().trim().isEmpty()) return null;

        String code = body.getCode().trim().toUpperCase();
        String name = body.getName().trim();

        boolean codeExists = roleMapper.selectCount(
                new LambdaQueryWrapper<SysRole>()
                        .eq(SysRole::getCode, code)
        ) > 0;
        if (codeExists) return null;

        boolean nameExists = roleMapper.selectCount(
                new LambdaQueryWrapper<SysRole>()
                        .eq(SysRole::getName, name)
        ) > 0;
        if (nameExists) return null;

        body.setCode(code);
        body.setName(name);

        roleMapper.insert(body);
        return body.getId();
    }

    public boolean update(Long id, SysRole body) {
        SysRole db = roleMapper.selectById(id);
        if (db == null || body == null) return false;

        if (body.getCode() == null || body.getCode().trim().isEmpty()) return false;
        if (body.getName() == null || body.getName().trim().isEmpty()) return false;

        String code = body.getCode().trim().toUpperCase();
        String name = body.getName().trim();

        boolean codeExists = roleMapper.selectCount(
                new LambdaQueryWrapper<SysRole>()
                        .eq(SysRole::getCode, code)
                        .ne(SysRole::getId, id)
        ) > 0;
        if (codeExists) return false;

        boolean nameExists = roleMapper.selectCount(
                new LambdaQueryWrapper<SysRole>()
                        .eq(SysRole::getName, name)
                        .ne(SysRole::getId, id)
        ) > 0;
        if (nameExists) return false;

        db.setCode(code);
        db.setName(name);

        return roleMapper.updateById(db) > 0;
    }

    public boolean delete(Long id) {
        SysRole db = roleMapper.selectById(id);
        if (db == null) return false;

        // 有用户绑定则不允许删除
        boolean hasBind = userRoleMapper.selectCount(
                new LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getRoleId, id)
        ) > 0;

        if (hasBind) return false;

        return roleMapper.deleteById(id) > 0;
    }
}