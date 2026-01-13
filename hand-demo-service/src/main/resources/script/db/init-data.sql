-- 创建用户表
CREATE TABLE IF NOT EXISTS demo_user (
                                         user_id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(128) NOT NULL COMMENT '用户名',
    real_name VARCHAR(128) NOT NULL COMMENT '真实姓名',
    email VARCHAR(128) COMMENT '邮箱',
    phone VARCHAR(32) COMMENT '手机号',
    tenant_id BIGINT(20) NOT NULL DEFAULT 0 COMMENT '租户ID',
    object_version_number BIGINT(20) DEFAULT 1 COMMENT '行版本号',
    creation_date DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    created_by INT(11) DEFAULT -1 COMMENT '创建人',
    last_updated_by INT(11) DEFAULT -1 COMMENT '最后更新人',
    last_update_date DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
    PRIMARY KEY (user_id),
    UNIQUE KEY uk_username (username, tenant_id)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 插入测试数据
INSERT INTO demo_user (username, real_name, email, phone, tenant_id)
VALUES ('admin', '管理员', 'admin@example.com', '13800138000', 0);

INSERT INTO demo_user (username, real_name, email, phone, tenant_id)
VALUES ('user1', '用户1', 'user1@example.com', '13800138001', 0);