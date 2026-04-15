package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.Reservation;
import com.cr.computing_resources.service.ReservationService;
import com.cr.computing_resources.mapper.ReservationMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【reservation(算力预约记录表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class ReservationServiceImpl extends ServiceImpl<ReservationMapper, Reservation>
    implements ReservationService{

}




