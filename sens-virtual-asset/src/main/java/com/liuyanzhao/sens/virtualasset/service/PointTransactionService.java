package com.liuyanzhao.sens.virtualasset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.virtualasset.entity.PointTransaction;

import java.math.BigDecimal;
import java.util.List;

/**
 * 积分交易记录服务接口
 * @author 言曌
 * @date 2023-05-03
 */
public interface PointTransactionService extends IService<PointTransaction> {

    /**
     * 创建积分交易记录
     * @param userId 用户ID
     * @param userName 用户名称
     * @param transactionType 交易类型
     * @param businessType 业务类型
     * @param businessId 业务ID
     * @param points 积分数量
     * @param beforePoints 交易前积分
     * @param afterPoints 交易后积分
     * @param description 描述
     * @param module 模块
     * @return 交易记录
     */
    PointTransaction createTransaction(String userId, String userName, String transactionType, 
                                        String businessType, String businessId, BigDecimal points,
                                        BigDecimal beforePoints, BigDecimal afterPoints, 
                                        String description, String module);

    /**
     * 根据用户ID查询交易记录
     * @param userId 用户ID
     * @param page 页码
     * @param size 每页数量
     * @return 交易记录分页
     */
    Page<PointTransaction> getByUserId(String userId, Integer page, Integer size);

    /**
     * 根据业务类型查询交易记录
     * @param businessType 业务类型
     * @param page 页码
     * @param size 每页数量
     * @return 交易记录分页
     */
    Page<PointTransaction> getByBusinessType(String businessType, Integer page, Integer size);
}
