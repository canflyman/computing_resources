package com.cr.computing_resources.controller;

import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.common.UserContext;
import com.cr.computing_resources.dto.UserChangePasswordDTO;
import com.cr.computing_resources.dto.UserLoginDTO;
import com.cr.computing_resources.dto.UserRechargeDTO;
import com.cr.computing_resources.dto.UserRegisterDTO;
import com.cr.computing_resources.dto.UserUpdateDTO;
import com.cr.computing_resources.entity.TransactionLog;
import com.cr.computing_resources.entity.User;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.TransactionLogService;
import com.cr.computing_resources.service.UserService;
import com.cr.computing_resources.util.JwtUtil;
import com.cr.computing_resources.vo.LoginResultVO;
import com.cr.computing_resources.vo.UserVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;
    private final TransactionLogService transactionLogService;

    public UserController(UserService userService, TransactionLogService transactionLogService) {
        this.userService = userService;
        this.transactionLogService = transactionLogService;
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<UserVO>> list() {
        List<User> users = userService.list();
        List<UserVO> vos = users.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<UserVO> detail(@PathVariable Integer id) {
        User user = userService.getById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return Result.success(convertToVO(user));
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody UserRegisterDTO dto) {
        User existing = userService.getOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User>().eq("user_phone", dto.getUserPhone())
        );
        if (existing != null) {
            throw new BusinessException("该手机号已被注册");
        }
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        user.setUserBalance(BigDecimal.ZERO);
        user.setUserStatus(1);
        user.setUserCreateTime(LocalDateTime.now());
        userService.save(user);
        return Result.success();
    }

    @PostMapping("/login")
    public Result<LoginResultVO<UserVO>> login(@Valid @RequestBody UserLoginDTO dto) {
        User user = userService.getOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User>().eq("user_phone", dto.getUserPhone())
        );
        if (user == null || !user.getUserPassword().equals(dto.getUserPassword())) {
            throw new BusinessException("账号或密码错误");
        }
        String token = JwtUtil.generateToken(user.getUserId(), "USER");
        UserVO vo = convertToVO(user);
        return Result.success(new LoginResultVO<>(token, vo));
    }

    @PutMapping("/update")
    @RequireRole({"ADMIN", "USER"})
    public Result<Void> update(@Valid @RequestBody UserUpdateDTO dto) {
        User existing = userService.getById(dto.getUserId());
        if (existing == null) {
            throw new BusinessException("用户不存在");
        }
        if (!"ADMIN".equals(UserContext.getRole()) && !dto.getUserId().equals(UserContext.getUserId())) {
            throw new BusinessException("无权限修改其他用户信息");
        }
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        if (dto.getUserPassword() == null || dto.getUserPassword().isBlank()) {
            user.setUserPassword(null);
        }
        userService.updateById(user);
        return Result.success();
    }

    @PostMapping("/recharge")
    @RequireRole({"ADMIN", "USER"})
    public Result<Void> recharge(@Valid @RequestBody UserRechargeDTO dto) {
        User user = userService.getById(dto.getUserId());
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (dto.getAmount() == null || dto.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("充值金额必须大于0");
        }

        user.setUserBalance(user.getUserBalance().add(dto.getAmount()));
        userService.updateById(user);

        TransactionLog log = new TransactionLog();
        log.setLogId(System.currentTimeMillis() + String.valueOf((int) (Math.random() * 1000)));
        log.setUserId(dto.getUserId());
        log.setTransType(1);
        log.setTransAmount(dto.getAmount());
        log.setTransTime(LocalDateTime.now());
        transactionLogService.save(log);

        return Result.success();
    }

    @PutMapping("/status/{id}")
    @RequireRole("ADMIN")
    public Result<Void> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        User user = userService.getById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (status != 0 && status != 1) {
            throw new BusinessException("状态值只能是 0 或 1");
        }
        user.setUserStatus(status);
        userService.updateById(user);
        return Result.success();
    }

    @PutMapping("/changePassword")
    @RequireRole("USER")
    public Result<Void> changePassword(@Valid @RequestBody UserChangePasswordDTO dto) {
        Integer currentUserId = UserContext.getUserId();
        User user = userService.getById(currentUserId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (!user.getUserPassword().equals(dto.getOldPassword())) {
            throw new BusinessException("旧密码错误");
        }
        user.setUserPassword(dto.getNewPassword());
        userService.updateById(user);
        return Result.success();
    }

    private UserVO convertToVO(User user) {
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        return vo;
    }
}
