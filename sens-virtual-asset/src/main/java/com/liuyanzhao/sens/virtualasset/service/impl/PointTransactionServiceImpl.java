package com.liuyanzhao.sens.virtualasset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.common.util.SnowFlakeUtil;
import com.liuyanzhao.sens.virtualasset.entity.PointTransaction;
import com.liuyanzhao.sens.virtualasset.mapper.PointTransactionMapper;
import com.liuyanzhao.sens.virtualasset.service.PointTransactionService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 积分交易记录服务实现类
 * @author 言曌
 * @date 2023-05-03
 */
@Service
public class PointTransactionServiceImpl extends ServiceImpl<PointTransactionMapper, PointTransaction> implements PointTransactionService {

    @Override
    public PointTransaction createTransaction(String userId, String userName, String transactionType,
                                               String businessType, String businessId, BigDecimal points,
                                               BigDecimal beforePoints, BigDecimal afterPoints,
                                               String description, String module) {
        PointTransaction transaction = new PointTransaction();
        transaction.setTransactionNo("TXN" + SnowFlakeUtil.getFlowIdInstance().nextId());
        transaction.setUserId(userId);
        transaction.setUserName(userName);
        transaction.setTransactionType(transactionType);
        transaction.setBusinessType(businessType);
        transaction.setBusinessId(businessId);
        transaction.setPoints(points);
        transaction.setBeforePoints(beforePoints);
        transaction.setAfterPoints(afterPoints);
        transaction.setDescription(description);
        transaction.setModule(module);
        transaction.setCreateTime(new Date());
        transaction.setCreateBy(userId);
        
        this.save(transaction);
        return transaction;
    }

    @Override
    public Page<PointTransaction> getByUserId(String userId, Integer page, Integer size) {
        Page<PointTransaction> pageParam = new Page<>(page, size);
        QueryWrapper<PointTransaction> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("create_time");
        return (Page<PointTransaction>) this.page(pageParam, queryWrapper);
    }

    @Override
    public Page<PointTransaction> getByBusinessType(String businessType, Integer page, Integer size) {
        Page<PointTransaction> pageParam = new Page<>(page, size);
        QueryWrapper<PointTransaction> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("business_type", businessType);
        queryWrapper.orderByDesc("create_time");
        return (Page<PointTransaction>) this.page(pageParam, queryWrapper);
    }
}
