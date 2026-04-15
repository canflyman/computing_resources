package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.Equipment;
import com.cr.computing_resources.service.EquipmentService;
import com.cr.computing_resources.mapper.EquipmentMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【equipment(算力物理设备表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class EquipmentServiceImpl extends ServiceImpl<EquipmentMapper, Equipment>
    implements EquipmentService{

}




