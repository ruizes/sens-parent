package com.liuyanzhao.sens.virtualasset.enums;

/**
 * 交易类型枚举
 * @author 言曌
 * @date 2023-05-03
 */
public enum TransactionTypeEnum {

    /**
     * 收入
     */
    INCOME("income", "收入"),

    /**
     * 支出
     */
    EXPENSE("expense", "支出");

    private String code;
    private String message;

    TransactionTypeEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
