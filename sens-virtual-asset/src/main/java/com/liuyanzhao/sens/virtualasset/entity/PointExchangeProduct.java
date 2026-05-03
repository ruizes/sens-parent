package com.liuyanzhao.sens.virtualasset.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 积分兑换商品实体类
 * @author 言曌
 * @date 2023-05-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("point_exchange_product")
public class PointExchangeProduct extends BaseEntity {

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品类型：VIP_MEMBER/SPECIAL_BADGE
     */
    private String productType;

    /**
     * 所需积分
     */
    private BigDecimal requiredPoints;

    /**
     * 商品价值（现金等价）
     */
    private BigDecimal value;

    /**
     * 有效期（天），0表示永久
     */
    private Integer validityDays;

    /**
     * 商品描述
     */
    private String description;

    /**
     * 库存数量，-1表示无限
     */
    private Integer stock;

    /**
     * 已兑换数量
     */
    private Integer exchangedCount;

    /**
     * 状态：1启用，0禁用
     */
    private Integer status;

    /**
     * 关联模块（如音乐、论坛等）
     */
    private String module;

    /**
     * 排序
     */
    private Integer sortOrder;
}
