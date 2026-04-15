package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.User;
import com.cr.computing_resources.service.UserService;
import com.cr.computing_resources.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【user(用户/租户信息表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




