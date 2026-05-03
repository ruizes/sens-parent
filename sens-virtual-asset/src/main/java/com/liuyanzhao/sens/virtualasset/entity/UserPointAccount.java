package com.liuyanzhao.sens.virtualasset.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 用户积分账户实体类
 * @author 言曌
 * @date 2023-05-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("user_point_account")
public class UserPointAccount extends BaseEntity {

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 总积分
     */
    private BigDecimal totalPoints = BigDecimal.ZERO;

    /**
     * 可用积分
     */
    private BigDecimal availablePoints = BigDecimal.ZERO;

    /**
     * 冻结积分
     */
    private BigDecimal frozenPoints = BigDecimal.ZERO;

    /**
     * 累计获得积分
     */
    private BigDecimal accumulatedPoints = BigDecimal.ZERO;

    /**
     * 累计消费积分
     */
    private BigDecimal consumedPoints = BigDecimal.ZERO;
}
