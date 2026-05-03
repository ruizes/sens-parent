package com.liuyanzhao.sens.virtualasset.service.impl;

import com.liuyanzhao.sens.virtualasset.constant.PointRuleConstant;
import com.liuyanzhao.sens.virtualasset.entity.UserPointAccount;
import com.liuyanzhao.sens.virtualasset.enums.BusinessTypeEnum;
import com.liuyanzhao.sens.virtualasset.enums.TransactionTypeEnum;
import com.liuyanzhao.sens.virtualasset.service.PointService;
import com.liuyanzhao.sens.virtualasset.service.PointTransactionService;
import com.liuyanzhao.sens.virtualasset.service.UserPointAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 积分服务实现类
 * @author 言曌
 * @date 2023-05-03
 */
@Service
public class PointServiceImpl implements PointService {

    @Autowired
    private UserPointAccountService userPointAccountService;

    @Autowired
    private PointTransactionService pointTransactionService;

    @Override
    public UserPointAccount getUserPointAccount(String userId) {
        return userPointAccountService.getByUserId(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean earnPointsFromBlog(String userId, String blogId, String blogTitle) {
        UserPointAccount account = userPointAccountService.getByUserId(userId);
        BigDecimal beforePoints = account.getAvailablePoints();
        BigDecimal points = PointRuleConstant.PUBLISH_BLOG_POINTS;
        
        // 增加积分
        boolean success = userPointAccountService.addPoints(userId, points);
        
        if (success) {
            // 创建交易记录
            UserPointAccount updatedAccount = userPointAccountService.getByUserId(userId);
            pointTransactionService.createTransaction(
                    userId,
                    account.getUserName(),
                    TransactionTypeEnum.INCOME.getCode(),
                    BusinessTypeEnum.PUBLISH_BLOG.getCode(),
                    blogId,
                    points,
                    beforePoints,
                    updatedAccount.getAvailablePoints(),
                    "发表博客《" + blogTitle + "》获得积分",
                    "blog"
            );
        }
        
        return success;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean earnPointsFromMusicComment(String userId, String musicId, String musicName) {
        UserPointAccount account = userPointAccountService.getByUserId(userId);
        BigDecimal beforePoints = account.getAvailablePoints();
        BigDecimal points = PointRuleConstant.COMMENT_MUSIC_POINTS;
        
        // 增加积分
        boolean success = userPointAccountService.addPoints(userId, points);
        
        if (success) {
            // 创建交易记录
            UserPointAccount updatedAccount = userPointAccountService.getByUserId(userId);
            pointTransactionService.createTransaction(
                    userId,
                    account.getUserName(),
                    TransactionTypeEnum.INCOME.getCode(),
                    BusinessTypeEnum.COMMENT_MUSIC.getCode(),
                    musicId,
                    points,
                    beforePoints,
                    updatedAccount.getAvailablePoints(),
                    "评论音乐《" + musicName + "》获得积分",
                    "music"
            );
        }
        
        return success;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean earnPointsFromTransaction(String userId, String orderId, BigDecimal transactionAmount) {
        UserPointAccount account = userPointAccountService.getByUserId(userId);
        BigDecimal beforePoints = account.getAvailablePoints();
        
        // 计算积分：交易金额 * 积分率
        BigDecimal points = transactionAmount.multiply(PointRuleConstant.TRANSACTION_POINT_RATE)
                .setScale(0, RoundingMode.DOWN);
        
        // 增加积分
        boolean success = userPointAccountService.addPoints(userId, points);
        
        if (success) {
            // 创建交易记录
            UserPointAccount updatedAccount = userPointAccountService.getByUserId(userId);
            pointTransactionService.createTransaction(
                    userId,
                    account.getUserName(),
                    TransactionTypeEnum.INCOME.getCode(),
                    BusinessTypeEnum.COMPLETE_TRANSACTION.getCode(),
                    orderId,
                    points,
                    beforePoints,
                    updatedAccount.getAvailablePoints(),
                    "完成订单获得积分，订单金额：" + transactionAmount + "元",
                    "mall"
            );
        }
        
        return success;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean usePointsForMallDeduction(String userId, String orderId, BigDecimal cashAmount) {
        // 将现金金额转换为积分
        BigDecimal points = cashToPoints(cashAmount);
        
        // 检查积分是否足够
        if (!hasEnoughPoints(userId, points)) {
            return false;
        }
        
        UserPointAccount account = userPointAccountService.getByUserId(userId);
        BigDecimal beforePoints = account.getAvailablePoints();
        
        // 扣除积分
        boolean success = userPointAccountService.deductPoints(userId, points);
        
        if (success) {
            // 创建交易记录
            UserPointAccount updatedAccount = userPointAccountService.getByUserId(userId);
            pointTransactionService.createTransaction(
                    userId,
                    account.getUserName(),
                    TransactionTypeEnum.EXPENSE.getCode(),
                    BusinessTypeEnum.MALL_DEDUCTION.getCode(),
                    orderId,
                    points,
                    beforePoints,
                    updatedAccount.getAvailablePoints(),
                    "使用积分抵扣现金，抵扣金额：" + cashAmount + "元",
                    "mall"
            );
        }
        
        return success;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean usePointsForVip(String userId, String vipType) {
        BigDecimal points;
        String vipName;
        
        // 根据VIP类型确定所需积分
        switch (vipType.toLowerCase()) {
            case "monthly":
                points = PointRuleConstant.VIP_MONTHLY_POINTS;
                vipName = "音乐VIP月卡";
                break;
            case "quarterly":
                points = PointRuleConstant.VIP_QUARTERLY_POINTS;
                vipName = "音乐VIP季卡";
                break;
            case "yearly":
                points = PointRuleConstant.VIP_YEARLY_POINTS;
                vipName = "音乐VIP年卡";
                break;
            default:
                return false;
        }
        
        // 检查积分是否足够
        if (!hasEnoughPoints(userId, points)) {
            return false;
        }
        
        UserPointAccount account = userPointAccountService.getByUserId(userId);
        BigDecimal beforePoints = account.getAvailablePoints();
        
        // 扣除积分
        boolean success = userPointAccountService.deductPoints(userId, points);
        
        if (success) {
            // 创建交易记录
            UserPointAccount updatedAccount = userPointAccountService.getByUserId(userId);
            pointTransactionService.createTransaction(
                    userId,
                    account.getUserName(),
                    TransactionTypeEnum.EXPENSE.getCode(),
                    BusinessTypeEnum.EXCHANGE_VIP.getCode(),
                    vipType,
                    points,
                    beforePoints,
                    updatedAccount.getAvailablePoints(),
                    "兑换" + vipName,
                    "music"
            );
        }
        
        return success;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean usePointsForBadge(String userId, String badgeId, String badgeName) {
        BigDecimal points = PointRuleConstant.SPECIAL_BADGE_POINTS;
        
        // 检查积分是否足够
        if (!hasEnoughPoints(userId, points)) {
            return false;
        }
        
        UserPointAccount account = userPointAccountService.getByUserId(userId);
        BigDecimal beforePoints = account.getAvailablePoints();
        
        // 扣除积分
        boolean success = userPointAccountService.deductPoints(userId, points);
        
        if (success) {
            // 创建交易记录
            UserPointAccount updatedAccount = userPointAccountService.getByUserId(userId);
            pointTransactionService.createTransaction(
                    userId,
                    account.getUserName(),
                    TransactionTypeEnum.EXPENSE.getCode(),
                    BusinessTypeEnum.PURCHASE_BADGE.getCode(),
                    badgeId,
                    points,
                    beforePoints,
                    updatedAccount.getAvailablePoints(),
                    "购买论坛特殊徽章：" + badgeName,
                    "forum"
            );
        }
        
        return success;
    }

    @Override
    public boolean hasEnoughPoints(String userId, BigDecimal points) {
        return userPointAccountService.hasEnoughPoints(userId, points);
    }

    @Override
    public BigDecimal cashToPoints(BigDecimal cashAmount) {
        // 1元 = 100积分
        return cashAmount.multiply(PointRuleConstant.POINT_TO_CASH_RATE)
                .setScale(0, RoundingMode.DOWN);
    }

    @Override
    public BigDecimal pointsToCash(BigDecimal points) {
        // 100积分 = 1元
        return points.divide(PointRuleConstant.POINT_TO_CASH_RATE, 2, RoundingMode.DOWN);
    }
}
