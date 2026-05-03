package com.liuyanzhao.sens.virtualasset.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 积分交易记录实体类
 * @author 言曌
 * @date 2023-05-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("point_transaction")
public class PointTransaction extends BaseEntity {

    /**
     * 交易流水号
     */
    private String transactionNo;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 交易类型：收入/支出
     */
    private String transactionType;

    /**
     * 业务类型：发表博客/评论音乐/完成交易/商城抵扣/兑换VIP/购买徽章
     */
    private String businessType;

    /**
     * 业务ID
     */
    private String businessId;

    /**
     * 交易积分
     */
    private BigDecimal points;

    /**
     * 交易前积分
     */
    private BigDecimal beforePoints;

    /**
     * 交易后积分
     */
    private BigDecimal afterPoints;

    /**
     * 交易描述
     */
    private String description;

    /**
     * 关联模块
     */
    private String module;
}
