package com.liuyanzhao.sens.virtualasset.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.virtualasset.entity.UserPointAccount;

import java.math.BigDecimal;

/**
 * 用户积分账户服务接口
 * @author 言曌
 * @date 2023-05-03
 */
public interface UserPointAccountService extends IService<UserPointAccount> {

    /**
     * 根据用户ID获取积分账户
     * @param userId 用户ID
     * @return 积分账户
     */
    UserPointAccount getByUserId(String userId);

    /**
     * 增加积分
     * @param userId 用户ID
     * @param points 积分数量
     * @return 是否成功
     */
    boolean addPoints(String userId, BigDecimal points);

    /**
     * 减少积分
     * @param userId 用户ID
     * @param points 积分数量
     * @return 是否成功
     */
    boolean deductPoints(String userId, BigDecimal points);

    /**
     * 检查积分是否足够
     * @param userId 用户ID
     * @param points 需要的积分
     * @return 是否足够
     */
    boolean hasEnoughPoints(String userId, BigDecimal points);
}
