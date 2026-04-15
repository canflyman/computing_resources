package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.Admin;
import com.cr.computing_resources.service.AdminService;
import com.cr.computing_resources.mapper.AdminMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【admin(管理员表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin>
    implements AdminService{

}




