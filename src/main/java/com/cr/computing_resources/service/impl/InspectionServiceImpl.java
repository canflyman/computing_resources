package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.Inspection;
import com.cr.computing_resources.service.InspectionService;
import com.cr.computing_resources.mapper.InspectionMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【inspection(设备定期检修记录表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class InspectionServiceImpl extends ServiceImpl<InspectionMapper, Inspection>
    implements InspectionService{

}




