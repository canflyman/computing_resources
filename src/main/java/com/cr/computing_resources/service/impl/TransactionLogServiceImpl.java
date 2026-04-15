package com.cr.computing_resources.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cr.computing_resources.entity.TransactionLog;
import com.cr.computing_resources.service.TransactionLogService;
import com.cr.computing_resources.mapper.TransactionLogMapper;
import org.springframework.stereotype.Service;

/**
* @author huifeidexiaoshuaige
* @description 针对表【transaction_log(资金交易流水审计表)】的数据库操作Service实现
* @createDate 2026-04-13 22:15:52
*/
@Service
public class TransactionLogServiceImpl extends ServiceImpl<TransactionLogMapper, TransactionLog>
    implements TransactionLogService{

}




