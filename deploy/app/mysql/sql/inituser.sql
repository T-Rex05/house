# 1.初始化数据库:创建nacos外置数据库frameworkjava_nacos_dev和脚手架业务数据库frameworkjava_dev
# 2.创建用户,用户名:dev 密码:1234
# 3.授予dev用户特定权限

CREATE database if NOT EXISTS `frameworkjava_nacos_dev` default character set utf8mb4 collate utf8mb4_general_ci;
CREATE database if NOT EXISTS `frameworkjava_dev` default character set utf8mb4 collate utf8mb4_general_ci;

-- 先删除用户（如果存在）
DROP USER IF EXISTS 'dev'@'%';

CREATE USER 'dev'@'%' IDENTIFIED BY '1234';
GRANT replication slave, replication client on *.* to 'dev'@'%';

GRANT ALL PRIVILEGES ON frameworkjava_nacos_dev.* TO 'dev'@'%';
GRANT ALL PRIVILEGES ON frameworkjava_dev.* TO 'dev'@'%';

FLUSH PRIVILEGES;