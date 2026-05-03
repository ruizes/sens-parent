-- 创建数据库
CREATE DATABASE IF NOT EXISTS sens_virtual_asset DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE sens_virtual_asset;

-- 用户积分账户表
CREATE TABLE IF NOT EXISTS user_point_account (
    id VARCHAR(64) PRIMARY KEY COMMENT '主键ID',
    user_id VARCHAR(64) NOT NULL COMMENT '用户ID',
    user_name VARCHAR(100) COMMENT '用户名称',
    total_points DECIMAL(18,2) DEFAULT 0.00 COMMENT '总积分',
    available_points DECIMAL(18,2) DEFAULT 0.00 COMMENT '可用积分',
    frozen_points DECIMAL(18,2) DEFAULT 0.00 COMMENT '冻结积分',
    accumulated_points DECIMAL(18,2) DEFAULT 0.00 COMMENT '累计获得积分',
    consumed_points DECIMAL(18,2) DEFAULT 0.00 COMMENT '累计消费积分',
    del_flag INT DEFAULT 0 COMMENT '删除状态：1删除，0未删除',
    create_by VARCHAR(64) COMMENT '创建人',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) COMMENT '更新人',
    update_time DATETIME COMMENT '更新时间',
    UNIQUE KEY uk_user_id (user_id),
    KEY idx_user_name (user_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户积分账户表';

-- 积分交易记录表
CREATE TABLE IF NOT EXISTS point_transaction (
    id VARCHAR(64) PRIMARY KEY COMMENT '主键ID',
    transaction_no VARCHAR(64) NOT NULL COMMENT '交易流水号',
    user_id VARCHAR(64) NOT NULL COMMENT '用户ID',
    user_name VARCHAR(100) COMMENT '用户名称',
    transaction_type VARCHAR(20) NOT NULL COMMENT '交易类型：income/expense',
    business_type VARCHAR(50) NOT NULL COMMENT '业务类型',
    business_id VARCHAR(64) COMMENT '业务ID',
    points DECIMAL(18,2) NOT NULL COMMENT '交易积分',
    before_points DECIMAL(18,2) COMMENT '交易前积分',
    after_points DECIMAL(18,2) COMMENT '交易后积分',
    description VARCHAR(500) COMMENT '交易描述',
    module VARCHAR(50) COMMENT '关联模块',
    del_flag INT DEFAULT 0 COMMENT '删除状态：1删除，0未删除',
    create_by VARCHAR(64) COMMENT '创建人',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) COMMENT '更新人',
    update_time DATETIME COMMENT '更新时间',
    UNIQUE KEY uk_transaction_no (transaction_no),
    KEY idx_user_id (user_id),
    KEY idx_business_type (business_type),
    KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分交易记录表';

-- 积分兑换商品表
CREATE TABLE IF NOT EXISTS point_exchange_product (
    id VARCHAR(64) PRIMARY KEY COMMENT '主键ID',
    product_name VARCHAR(200) NOT NULL COMMENT '商品名称',
    product_type VARCHAR(50) NOT NULL COMMENT '商品类型：VIP_MEMBER/SPECIAL_BADGE',
    required_points DECIMAL(18,2) NOT NULL COMMENT '所需积分',
    value DECIMAL(18,2) COMMENT '商品价值（现金等价）',
    validity_days INT DEFAULT 0 COMMENT '有效期（天），0表示永久',
    description VARCHAR(500) COMMENT '商品描述',
    stock INT DEFAULT -1 COMMENT '库存数量，-1表示无限',
    exchanged_count INT DEFAULT 0 COMMENT '已兑换数量',
    status INT DEFAULT 1 COMMENT '状态：1启用，0禁用',
    module VARCHAR(50) COMMENT '关联模块',
    sort_order INT DEFAULT 0 COMMENT '排序',
    del_flag INT DEFAULT 0 COMMENT '删除状态：1删除，0未删除',
    create_by VARCHAR(64) COMMENT '创建人',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) COMMENT '更新人',
    update_time DATETIME COMMENT '更新时间',
    KEY idx_product_type (product_type),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分兑换商品表';

-- 插入默认兑换商品数据
INSERT INTO point_exchange_product (id, product_name, product_type, required_points, value, validity_days, description, stock, exchanged_count, status, module, sort_order, create_time) VALUES
('vip_monthly', '音乐VIP月卡', 'VIP_MEMBER', 300.00, 30.00, 30, '音乐VIP会员月卡，畅享高品质音乐', -1, 0, 1, 'music', 1, NOW()),
('vip_quarterly', '音乐VIP季卡', 'VIP_MEMBER', 800.00, 80.00, 90, '音乐VIP会员季卡，畅享高品质音乐', -1, 0, 1, 'music', 2, NOW()),
('vip_yearly', '音乐VIP年卡', 'VIP_MEMBER', 3000.00, 300.00, 365, '音乐VIP会员年卡，畅享高品质音乐', -1, 0, 1, 'music', 3, NOW()),
('badge_diamond', '钻石会员徽章', 'SPECIAL_BADGE', 500.00, 50.00, 0, '论坛钻石会员专属徽章，彰显尊贵身份', -1, 0, 1, 'forum', 1, NOW()),
('badge_gold', '黄金会员徽章', 'SPECIAL_BADGE', 300.00, 30.00, 0, '论坛黄金会员专属徽章，彰显尊贵身份', -1, 0, 1, 'forum', 2, NOW()),
('badge_silver', '白银会员徽章', 'SPECIAL_BADGE', 100.00, 10.00, 0, '论坛白银会员专属徽章，彰显尊贵身份', -1, 0, 1, 'forum', 3, NOW());
