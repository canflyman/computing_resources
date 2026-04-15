package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.Maintenance;
import com.cr.computing_resources.service.MaintenanceService;
import com.cr.computing_resources.mapper.MaintenanceMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【maintenance(异常抢修/维修处理记录表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class MaintenanceServiceImpl extends ServiceImpl<MaintenanceMapper, Maintenance>
    implements MaintenanceService{

}




