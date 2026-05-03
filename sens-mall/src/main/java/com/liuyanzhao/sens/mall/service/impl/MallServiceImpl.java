package com.liuyanzhao.sens.mall.service.impl;

import com.liuyanzhao.sens.mall.client.PointServiceClient;
import com.liuyanzhao.sens.mall.service.MallService;
import com.liuyanzhao.sens.common.util.SnowFlakeUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * 商城服务实现类
 * @author 言曌
 * @date 2023-05-03
 */
@Service
public class MallServiceImpl implements MallService {

    private static final Logger logger = LoggerFactory.getLogger(MallServiceImpl.class);

    @Autowired
    private PointServiceClient pointServiceClient;

    @Override
    public boolean completeTransaction(String userId, String orderId, BigDecimal orderAmount) {
        try {
            // 1. 如果订单ID为空，生成订单ID
            if (orderId == null || orderId.isEmpty()) {
                orderId = "order" + SnowFlakeUtil.getFlowIdInstance().nextId();
            }
            
            logger.info("用户 {} 完成交易: orderId={}, orderAmount={}", userId, orderId, orderAmount);
            
            // 2. 这里可以添加保存订单到数据库的逻辑
            // 为了简化演示，我们跳过实际的数据库保存
            
            // 3. 调用积分服务，为用户增加积分（交易金额的1%）
            boolean pointsSuccess = pointServiceClient.earnPointsFromTransaction(userId, orderId, orderAmount);
            
            if (pointsSuccess) {
                logger.info("用户 {} 完成交易获得积分成功", userId);
            } else {
                logger.warn("用户 {} 完成交易获得积分失败", userId);
            }
            
            return true;
        } catch (Exception e) {
            logger.error("完成交易失败", e);
            return false;
        }
    }
}
