-- 用户积分账户表
CREATE TABLE IF NOT EXISTS user_point_account (
    id VARCHAR(64) PRIMARY KEY,
    user_id VARCHAR(64) NOT NULL,
    user_name VARCHAR(100),
    total_points DECIMAL(18,2) DEFAULT 0.00,
    available_points DECIMAL(18,2) DEFAULT 0.00,
    frozen_points DECIMAL(18,2) DEFAULT 0.00,
    accumulated_points DECIMAL(18,2) DEFAULT 0.00,
    consumed_points DECIMAL(18,2) DEFAULT 0.00,
    del_flag INT DEFAULT 0,
    create_by VARCHAR(64),
    create_time TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP,
    UNIQUE (user_id)
);

-- 积分交易记录表
CREATE TABLE IF NOT EXISTS point_transaction (
    id VARCHAR(64) PRIMARY KEY,
    transaction_no VARCHAR(64) NOT NULL,
    user_id VARCHAR(64) NOT NULL,
    user_name VARCHAR(100),
    transaction_type VARCHAR(20) NOT NULL,
    business_type VARCHAR(50) NOT NULL,
    business_id VARCHAR(64),
    points DECIMAL(18,2) NOT NULL,
    before_points DECIMAL(18,2),
    after_points DECIMAL(18,2),
    description VARCHAR(500),
    module VARCHAR(50),
    del_flag INT DEFAULT 0,
    create_by VARCHAR(64),
    create_time TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP,
    UNIQUE (transaction_no)
);

-- 积分兑换商品表
CREATE TABLE IF NOT EXISTS point_exchange_product (
    id VARCHAR(64) PRIMARY KEY,
    product_name VARCHAR(200) NOT NULL,
    product_type VARCHAR(50) NOT NULL,
    required_points DECIMAL(18,2) NOT NULL,
    value DECIMAL(18,2),
    validity_days INT DEFAULT 0,
    description VARCHAR(500),
    stock INT DEFAULT -1,
    exchanged_count INT DEFAULT 0,
    status INT DEFAULT 1,
    module VARCHAR(50),
    sort_order INT DEFAULT 0,
    del_flag INT DEFAULT 0,
    create_by VARCHAR(64),
    create_time TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP
);

-- 插入默认兑换商品数据
INSERT INTO point_exchange_product (id, product_name, product_type, required_points, value, validity_days, description, stock, exchanged_count, status, module, sort_order, create_time) VALUES
('vip_monthly', '音乐VIP月卡', 'VIP_MEMBER', 300.00, 30.00, 30, '音乐VIP会员月卡，畅享高品质音乐', -1, 0, 1, 'music', 1, CURRENT_TIMESTAMP()),
('vip_quarterly', '音乐VIP季卡', 'VIP_MEMBER', 800.00, 80.00, 90, '音乐VIP会员季卡，畅享高品质音乐', -1, 0, 1, 'music', 2, CURRENT_TIMESTAMP()),
('vip_yearly', '音乐VIP年卡', 'VIP_MEMBER', 3000.00, 300.00, 365, '音乐VIP会员年卡，畅享高品质音乐', -1, 0, 1, 'music', 3, CURRENT_TIMESTAMP()),
('badge_diamond', '钻石会员徽章', 'SPECIAL_BADGE', 500.00, 50.00, 0, '论坛钻石会员专属徽章，彰显尊贵身份', -1, 0, 1, 'forum', 1, CURRENT_TIMESTAMP()),
('badge_gold', '黄金会员徽章', 'SPECIAL_BADGE', 300.00, 30.00, 0, '论坛黄金会员专属徽章，彰显尊贵身份', -1, 0, 1, 'forum', 2, CURRENT_TIMESTAMP()),
('badge_silver', '白银会员徽章', 'SPECIAL_BADGE', 100.00, 10.00, 0, '论坛白银会员专属徽章，彰显尊贵身份', -1, 0, 1, 'forum', 3, CURRENT_TIMESTAMP());
