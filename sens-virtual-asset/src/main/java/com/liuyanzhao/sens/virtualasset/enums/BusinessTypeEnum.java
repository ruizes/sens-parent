package com.liuyanzhao.sens.virtualasset.enums;

/**
 * 业务类型枚举
 * @author 言曌
 * @date 2023-05-03
 */
public enum BusinessTypeEnum {

    /**
     * 发表博客
     */
    PUBLISH_BLOG("publish_blog", "发表博客", TransactionTypeEnum.INCOME),

    /**
     * 评论音乐
     */
    COMMENT_MUSIC("comment_music", "评论音乐", TransactionTypeEnum.INCOME),

    /**
     * 完成交易
     */
    COMPLETE_TRANSACTION("complete_transaction", "完成交易", TransactionTypeEnum.INCOME),

    /**
     * 商城抵扣现金
     */
    MALL_DEDUCTION("mall_deduction", "商城抵扣现金", TransactionTypeEnum.EXPENSE),

    /**
     * 兑换音乐VIP会员
     */
    EXCHANGE_VIP("exchange_vip", "兑换音乐VIP会员", TransactionTypeEnum.EXPENSE),

    /**
     * 购买论坛特殊徽章
     */
    PURCHASE_BADGE("purchase_badge", "购买论坛特殊徽章", TransactionTypeEnum.EXPENSE);

    private String code;
    private String message;
    private TransactionTypeEnum transactionType;

    BusinessTypeEnum(String code, String message, TransactionTypeEnum transactionType) {
        this.code = code;
        this.message = message;
        this.transactionType = transactionType;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public TransactionTypeEnum getTransactionType() {
        return transactionType;
    }
}
