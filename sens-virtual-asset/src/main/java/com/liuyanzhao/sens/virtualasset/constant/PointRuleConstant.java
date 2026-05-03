package com.liuyanzhao.sens.virtualasset.constant;

import java.math.BigDecimal;

/**
 * 积分规则常量
 * @author 言曌
 * @date 2023-05-03
 */
public class PointRuleConstant {

    /**
     * 发表博客获得的积分
     */
    public static final BigDecimal PUBLISH_BLOG_POINTS = new BigDecimal("10");

    /**
     * 评论音乐获得的积分
     */
    public static final BigDecimal COMMENT_MUSIC_POINTS = new BigDecimal("5");

    /**
     * 完成交易获得的积分（按交易金额的1%计算）
     */
    public static final BigDecimal TRANSACTION_POINT_RATE = new BigDecimal("0.01");

    /**
     * 积分与现金的兑换比例（100积分=1元）
     */
    public static final BigDecimal POINT_TO_CASH_RATE = new BigDecimal("100");

    /**
     * 音乐VIP会员（月卡）所需积分
     */
    public static final BigDecimal VIP_MONTHLY_POINTS = new BigDecimal("300");

    /**
     * 音乐VIP会员（季卡）所需积分
     */
    public static final BigDecimal VIP_QUARTERLY_POINTS = new BigDecimal("800");

    /**
     * 音乐VIP会员（年卡）所需积分
     */
    public static final BigDecimal VIP_YEARLY_POINTS = new BigDecimal("3000");

    /**
     * 论坛特殊徽章所需积分
     */
    public static final BigDecimal SPECIAL_BADGE_POINTS = new BigDecimal("500");
}
