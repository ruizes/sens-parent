package com.liuyanzhao.sens.mall.service;

import java.math.BigDecimal;

/**
 * 商城服务接口
 * @author 言曌
 * @date 2023-05-03
 */
public interface MallService {

    /**
     * 完成交易
     * @param userId 用户ID
     * @param orderId 订单ID
     * @param orderAmount 订单金额
     * @return 是否成功
     */
    boolean completeTransaction(String userId, String orderId, BigDecimal orderAmount);
}
