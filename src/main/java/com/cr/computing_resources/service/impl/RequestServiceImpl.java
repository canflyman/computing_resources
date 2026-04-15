package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.Request;
import com.cr.computing_resources.service.RequestService;
import com.cr.computing_resources.mapper.RequestMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【request(设备故障报修工单表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class RequestServiceImpl extends ServiceImpl<RequestMapper, Request>
    implements RequestService{

}




