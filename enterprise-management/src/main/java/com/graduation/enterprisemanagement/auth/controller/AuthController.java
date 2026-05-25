package com.graduation.enterprisemanagement.auth.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.graduation.enterprisemanagement.auth.dto.LoginDTO;
import com.graduation.enterprisemanagement.auth.entity.SysRole;
import com.graduation.enterprisemanagement.auth.entity.SysUserRole;
import com.graduation.enterprisemanagement.auth.mapper.SysRoleMapper;
import com.graduation.enterprisemanagement.auth.mapper.SysUserRoleMapper;
import com.graduation.enterprisemanagement.hr.entity.SysUser;
import com.graduation.enterprisemanagement.hr.mapper.SysUserMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final SysUserMapper userMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysRoleMapper roleMapper;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthController(SysUserMapper userMapper,
                          SysUserRoleMapper userRoleMapper,
                          SysRoleMapper roleMapper) {
        this.userMapper = userMapper;
        this.userRoleMapper = userRoleMapper;
        this.roleMapper = roleMapper;
    }

    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody LoginDTO dto){

        SysUser user = userMapper.selectOne(
                new LambdaQueryWrapper<SysUser>()
                        .eq(SysUser::getUsername,dto.getUsername())
                        .last("limit 1")
        );

        if(user == null){
            return fail("用户名或密码错误");
        }

        if(user.getEnabled() == 0){
            return fail("账号已禁用");
        }

        if(!encoder.matches(dto.getPassword(),user.getPasswordHash())){
            return fail("用户名或密码错误");
        }

        SysUserRole ur = userRoleMapper.selectOne(
                new LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getUserId,user.getId())
                        .last("limit 1")
        );

        String roleCode = "EMPLOYEE";

        if(ur != null){
            SysRole role = roleMapper.selectById(ur.getRoleId());
            if(role != null){
                roleCode = role.getCode();
            }
        }

        Map<String,Object> res = new LinkedHashMap<>();

        res.put("ok",true);
        res.put("userId",user.getId());
        res.put("username",user.getUsername());
        res.put("employeeId",user.getEmployeeId());
        res.put("roleCode",roleCode);

        return res;
    }

    private Map<String,Object> fail(String msg){
        Map<String,Object> m = new LinkedHashMap<>();
        m.put("ok",false);
        m.put("message",msg);
        return m;
    }
}