package com.cr.computing_resources.controller;

import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.common.UserContext;
import com.cr.computing_resources.dto.AdminAddDTO;
import com.cr.computing_resources.dto.AdminLoginDTO;
import com.cr.computing_resources.dto.AdminUpdateDTO;
import com.cr.computing_resources.entity.Admin;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.AdminService;
import com.cr.computing_resources.util.JwtUtil;
import com.cr.computing_resources.vo.AdminVO;
import com.cr.computing_resources.vo.LoginResultVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public Result<LoginResultVO<AdminVO>> login(@Valid @RequestBody AdminLoginDTO dto) {
        Admin admin = adminService.getOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Admin>().eq("admin_phone", dto.getAdminPhone())
        );
        if (admin == null || !admin.getAdminPassword().equals(dto.getAdminPassword())) {
            throw new BusinessException("账号或密码错误");
        }
        String token = JwtUtil.generateToken(admin.getAdminId(), "ADMIN");
        AdminVO vo = convertToVO(admin);
        return Result.success(new LoginResultVO<>(token, vo));
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<AdminVO>> list() {
        List<Admin> admins = adminService.list();
        List<AdminVO> vos = admins.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    @RequireRole("ADMIN")
    public Result<AdminVO> detail(@PathVariable Integer id) {
        Admin admin = adminService.getById(id);
        if (admin == null) {
            throw new BusinessException("管理员不存在");
        }
        return Result.success(convertToVO(admin));
    }

    @PostMapping("/add")
    @RequireRole("ADMIN")
    public Result<Void> add(@Valid @RequestBody AdminAddDTO dto) {
        Admin admin = new Admin();
        BeanUtils.copyProperties(dto, admin);
        adminService.save(admin);
        return Result.success();
    }

    @PutMapping("/update")
    @RequireRole("ADMIN")
    public Result<Void> update(@Valid @RequestBody AdminUpdateDTO dto) {
        Admin existing = adminService.getById(dto.getAdminId());
        if (existing == null) {
            throw new BusinessException("管理员不存在");
        }
        Admin admin = new Admin();
        BeanUtils.copyProperties(dto, admin);
        if (dto.getAdminPassword() == null || dto.getAdminPassword().isBlank()) {
            admin.setAdminPassword(null);
        }
        adminService.updateById(admin);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @RequireRole("ADMIN")
    public Result<Void> delete(@PathVariable Integer id) {
        Admin existing = adminService.getById(id);
        if (existing == null) {
            throw new BusinessException("管理员不存在");
        }
        Integer currentId = UserContext.getUserId();
        if (currentId != null && currentId.equals(id)) {
            throw new BusinessException("不能删除当前登录的管理员账号");
        }
        adminService.removeById(id);
        return Result.success();
    }

    private AdminVO convertToVO(Admin admin) {
        AdminVO vo = new AdminVO();
        BeanUtils.copyProperties(admin, vo);
        return vo;
    }
}
