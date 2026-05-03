package com.liuyanzhao.sens.virtualasset.service;

import com.liuyanzhao.sens.virtualasset.entity.UserPointAccount;

import java.math.BigDecimal;

/**
 * 积分服务接口
 * 处理积分的获取和使用
 * @author 言曌
 * @date 2023-05-03
 */
public interface PointService {

    /**
     * 获取用户积分账户
     * @param userId 用户ID
     * @return 积分账户
     */
    UserPointAccount getUserPointAccount(String userId);

    /**
     * 发表博客获得积分
     * @param userId 用户ID
     * @param blogId 博客ID
     * @param blogTitle 博客标题
     * @return 是否成功
     */
    boolean earnPointsFromBlog(String userId, String blogId, String blogTitle);

    /**
     * 评论音乐获得积分
     * @param userId 用户ID
     * @param musicId 音乐ID
     * @param musicName 音乐名称
     * @return 是否成功
     */
    boolean earnPointsFromMusicComment(String userId, String musicId, String musicName);

    /**
     * 完成交易获得积分
     * @param userId 用户ID
     * @param orderId 订单ID
     * @param transactionAmount 交易金额
     * @return 是否成功
     */
    boolean earnPointsFromTransaction(String userId, String orderId, BigDecimal transactionAmount);

    /**
     * 在商城抵扣现金
     * @param userId 用户ID
     * @param orderId 订单ID
     * @param cashAmount 现金金额
     * @return 是否成功
     */
    boolean usePointsForMallDeduction(String userId, String orderId, BigDecimal cashAmount);

    /**
     * 兑换音乐VIP会员
     * @param userId 用户ID
     * @param vipType VIP类型（monthly/quarterly/yearly）
     * @return 是否成功
     */
    boolean usePointsForVip(String userId, String vipType);

    /**
     * 购买论坛特殊徽章
     * @param userId 用户ID
     * @param badgeId 徽章ID
     * @param badgeName 徽章名称
     * @return 是否成功
     */
    boolean usePointsForBadge(String userId, String badgeId, String badgeName);

    /**
     * 检查积分是否足够
     * @param userId 用户ID
     * @param points 需要的积分
     * @return 是否足够
     */
    boolean hasEnoughPoints(String userId, BigDecimal points);

    /**
     * 现金转换为积分
     * @param cashAmount 现金金额
     * @return 积分数量
     */
    BigDecimal cashToPoints(BigDecimal cashAmount);

    /**
     * 积分转换为现金
     * @param points 积分数量
     * @return 现金金额
     */
    BigDecimal pointsToCash(BigDecimal points);
}
