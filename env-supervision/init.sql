-- ============================================================
-- 东软环保公众监督系统 - 数据库建表脚本
-- 数据库名称：env_supervision
-- ============================================================

CREATE DATABASE IF NOT EXISTS env_supervision
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE env_supervision;

-- -----------------------------------------------------------
-- 1. supervisor - 监督员表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS supervisor (
    id          INT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    username    VARCHAR(50)  NOT NULL COMMENT '用户名',
    password    VARCHAR(100) NOT NULL COMMENT '密码',
    name        VARCHAR(50)  DEFAULT NULL COMMENT '姓名',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '电话',
    email       VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    remark      VARCHAR(255) DEFAULT NULL COMMENT '备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='监督员表';

-- -----------------------------------------------------------
-- 2. grid_province - 省级网格表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS grid_province (
    province_id   INT AUTO_INCREMENT PRIMARY KEY COMMENT '省份ID',
    province_name VARCHAR(50)  NOT NULL COMMENT '省份名称',
    province_code VARCHAR(20)  DEFAULT NULL COMMENT '省份编码',
    description   VARCHAR(255) DEFAULT NULL COMMENT '描述',
    remark        VARCHAR(255) DEFAULT NULL COMMENT '备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='省级网格表';

-- -----------------------------------------------------------
-- 3. grid_city - 市级网格表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS grid_city (
    city_id     INT AUTO_INCREMENT PRIMARY KEY COMMENT '城市ID',
    province_id INT          NOT NULL COMMENT '所属省份ID',
    city_name   VARCHAR(50)  NOT NULL COMMENT '城市名称',
    city_code   VARCHAR(20)  DEFAULT NULL COMMENT '城市编码',
    description VARCHAR(255) DEFAULT NULL COMMENT '描述',
    remark      VARCHAR(255) DEFAULT NULL COMMENT '备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='市级网格表';

-- -----------------------------------------------------------
-- 4. aqi - 空气质量等级表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS aqi (
    aqi_id          INT AUTO_INCREMENT PRIMARY KEY COMMENT 'AQI ID',
    chinese_explain VARCHAR(50)  DEFAULT NULL COMMENT '中文说明',
    aqi_explain     VARCHAR(50)  DEFAULT NULL COMMENT '英文说明',
    color           VARCHAR(20)  DEFAULT NULL COMMENT '颜色',
    health_impact   VARCHAR(255) DEFAULT NULL COMMENT '健康影响',
    take_steps      VARCHAR(255) DEFAULT NULL COMMENT '建议措施',
    so2_min         INT          DEFAULT NULL COMMENT 'SO2 最小值',
    so2_max         INT          DEFAULT NULL COMMENT 'SO2 最大值',
    co_min          INT          DEFAULT NULL COMMENT 'CO 最小值',
    co_max          INT          DEFAULT NULL COMMENT 'CO 最大值',
    spm_min         INT          DEFAULT NULL COMMENT 'SPM 最小值',
    spm_max         INT          DEFAULT NULL COMMENT 'SPM 最大值',
    remarks         VARCHAR(255) DEFAULT NULL COMMENT '备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='空气质量等级表';

-- -----------------------------------------------------------
-- 5. admins - 管理员表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS admins (
    admin_id   INT AUTO_INCREMENT PRIMARY KEY COMMENT '管理员ID',
    admin_code VARCHAR(50)  NOT NULL COMMENT '登录编码',
    username   VARCHAR(50)  DEFAULT NULL COMMENT '用户名',
    password   VARCHAR(100) NOT NULL COMMENT '密码',
    name       VARCHAR(50)  DEFAULT NULL COMMENT '姓名',
    phone      VARCHAR(20)  DEFAULT NULL COMMENT '电话',
    email      VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    role       VARCHAR(20)  DEFAULT NULL COMMENT '角色',
    remark     VARCHAR(255) DEFAULT NULL COMMENT '备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- -----------------------------------------------------------
-- 6. aqi_feedback - 空气质量反馈表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS aqi_feedback (
    af_id           INT AUTO_INCREMENT PRIMARY KEY COMMENT '反馈ID',
    tel_id          VARCHAR(50)  NOT NULL COMMENT '用户电话ID',
    province_id     INT          DEFAULT NULL COMMENT '省份ID',
    city_id         INT          DEFAULT NULL COMMENT '城市ID',
    address         VARCHAR(255) DEFAULT NULL COMMENT '地址',
    information     VARCHAR(500) DEFAULT NULL COMMENT '反馈信息',
    estimated_grade INT          DEFAULT NULL COMMENT '预估等级',
    af_date         VARCHAR(20)  DEFAULT NULL COMMENT '反馈日期',
    af_time         VARCHAR(20)  DEFAULT NULL COMMENT '反馈时间',
    state           INT          DEFAULT 0 COMMENT '状态：0待处理 1处理中 2已处理',
    member_id       INT          DEFAULT NULL COMMENT '指派的网格员ID',
    actual_so2      INT          DEFAULT NULL COMMENT '实测SO2',
    actual_co       INT          DEFAULT NULL COMMENT '实测CO',
    actual_spm      INT          DEFAULT NULL COMMENT '实测SPM',
    actual_grade    INT          DEFAULT NULL COMMENT '实测等级',
    remark          VARCHAR(255) DEFAULT NULL COMMENT '备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='空气质量反馈表';

-- -----------------------------------------------------------
-- 7. grid_member - 网格员表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS grid_member (
    member_id   INT AUTO_INCREMENT PRIMARY KEY COMMENT '网格员ID',
    name        VARCHAR(50)  NOT NULL COMMENT '姓名',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '电话',
    password    VARCHAR(100) DEFAULT NULL COMMENT '密码',
    province_id INT          DEFAULT NULL COMMENT '所属省份ID',
    city_id     INT          DEFAULT NULL COMMENT '所属城市ID',
    role        VARCHAR(20)  DEFAULT NULL COMMENT '角色',
    remark      VARCHAR(255) DEFAULT NULL COMMENT '备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='网格员表';

-- -----------------------------------------------------------
-- 插入测试数据
-- -----------------------------------------------------------

-- supervisor 测试数据
INSERT INTO supervisor (username, password, name, phone, email) VALUES
('zhangsan', '123456', '张三', '13800138001', 'zhangsan@test.com'),
('lisi',     '123456', '李四', '13800138002', 'lisi@test.com');

-- grid_province 测试数据（全国34个省级行政区）
INSERT INTO grid_province (province_name, province_code) VALUES
('北京市', 'BJ'),
('天津市', 'TJ'),
('上海市', 'SH'),
('重庆市', 'CQ'),
('河北省', 'HE'),
('山西省', 'SX'),
('辽宁省', 'LN'),
('吉林省', 'JL'),
('黑龙江省', 'HL'),
('江苏省', 'JS'),
('浙江省', 'ZJ'),
('安徽省', 'AH'),
('福建省', 'FJ'),
('江西省', 'JX'),
('山东省', 'SD'),
('河南省', 'HA'),
('湖北省', 'HB'),
('湖南省', 'HN'),
('广东省', 'GD'),
('广西壮族自治区', 'GX'),
('海南省', 'HI'),
('四川省', 'SC'),
('贵州省', 'GZ'),
('云南省', 'YN'),
('西藏自治区', 'XZ'),
('陕西省', 'SN'),
('甘肃省', 'GS'),
('青海省', 'QH'),
('宁夏回族自治区', 'NX'),
('新疆维吾尔自治区', 'XJ'),
('内蒙古自治区', 'NM'),
('香港特别行政区', 'HK'),
('澳门特别行政区', 'MO'),
('台湾省', 'TW');

-- grid_city 测试数据（每个省3-5个主要城市）
INSERT INTO grid_city (province_id, city_name, city_code) VALUES
(1, '北京市', 'BJ'),
(2, '天津市', 'TJ'),
(3, '上海市', 'SH'),
(4, '重庆市', 'CQ'), (4, '万州区', 'WZ'), (4, '涪陵区', 'FL'), (4, '渝中区', 'YZ'), (4, '江北区', 'JB'), (4, '沙坪坝区', 'SPB'), (4, '九龙坡区', 'JLP'), (4, '南岸区', 'NA'), (4, '北碚区', 'BB'), (4, '渝北区', 'YB'), (4, '巴南区', 'BN'), (4, '长寿区', 'CS'), (4, '江津区', 'JJ'), (4, '合川区', 'HC'), (4, '永川区', 'YC'), (4, '南川区', 'NC'), (4, '綦江区', 'QJ'), (4, '大足区', 'DZ'), (4, '璧山区', 'BS'), (4, '铜梁区', 'TL'), (4, '潼南区', 'TN'), (4, '荣昌区', 'RC'), (4, '开州区', 'KZ'), (4, '梁平区', 'LP'), (4, '武隆区', 'WL'),
(5, '石家庄市', 'SJZ'), (5, '唐山市', 'TS'), (5, '保定市', 'BD'), (5, '邯郸市', 'HD'),
(6, '太原市', 'TY'), (6, '大同市', 'DT'), (6, '运城市', 'YC'), (6, '长治市', 'CZ'),
(7, '沈阳市', 'SY'), (7, '大连市', 'DL'), (7, '鞍山市', 'AS'), (7, '锦州市', 'JZ'),
(8, '长春市', 'CC'), (8, '吉林市', 'JL'), (8, '延吉市', 'YJ'), (8, '四平市', 'SP'),
(9, '哈尔滨市', 'HRB'), (9, '大庆市', 'DQ'), (9, '齐齐哈尔市', 'QQHE'), (9, '牡丹江市', 'MDJ'),
(10, '南京市', 'NJ'), (10, '苏州市', 'SZ'), (10, '无锡市', 'WX'), (10, '常州市', 'CZ'), (10, '南通市', 'NT'),
(11, '杭州市', 'HZ'), (11, '宁波市', 'NB'), (11, '温州市', 'WZ'), (11, '义乌市', 'YW'),
(12, '合肥市', 'HF'), (12, '芜湖市', 'WH'), (12, '黄山市', 'HS'), (12, '蚌埠市', 'BB'),
(13, '福州市', 'FZ'), (13, '厦门市', 'XM'), (13, '泉州市', 'QZ'), (13, '漳州市', 'ZZ'),
(14, '南昌市', 'NC'), (14, '九江市', 'JJ'), (14, '赣州市', 'GZ'), (14, '景德镇市', 'JDZ'),
(15, '济南市', 'JN'), (15, '青岛市', 'QD'), (15, '烟台市', 'YT'), (15, '潍坊市', 'WF'), (15, '临沂市', 'LY'),
(16, '郑州市', 'ZZ'), (16, '洛阳市', 'LY'), (16, '开封市', 'KF'), (16, '南阳市', 'NY'),
(17, '武汉市', 'WH'), (17, '宜昌市', 'YC'), (17, '襄阳市', 'XY'), (17, '荆州市', 'JZ'),
(18, '长沙市', 'CS'), (18, '株洲市', 'ZZ'), (18, '衡阳市', 'HY'), (18, '张家界市', 'ZJJ'),
(19, '广州市', 'GZ'), (19, '深圳市', 'SZ'), (19, '东莞市', 'DG'), (19, '佛山市', 'FS'), (19, '珠海市', 'ZH'),
(20, '南宁市', 'NN'), (20, '桂林市', 'GL'), (20, '柳州市', 'LZ'), (20, '北海市', 'BH'),
(21, '海口市', 'HK'), (21, '三亚市', 'SY'), (21, '三沙市', 'SS'),
(22, '成都市', 'CD'), (22, '绵阳市', 'MY'), (22, '德阳市', 'DY'), (22, '宜宾市', 'YB'),
(23, '贵阳市', 'GY'), (23, '遵义市', 'ZY'), (23, '六盘水市', 'LPS'), (23, '黔东南州', 'QDN'),
(24, '昆明市', 'KM'), (24, '大理市', 'DL'), (24, '丽江市', 'LJ'), (24, '曲靖市', 'QJ'),
(25, '拉萨市', 'LS'), (25, '日喀则市', 'RKZ'), (25, '林芝市', 'LZ'),
(26, '西安市', 'XA'), (26, '宝鸡市', 'BJ'), (26, '咸阳市', 'XY'), (26, '延安市', 'YA'),
(27, '兰州市', 'LZ'), (27, '酒泉市', 'JQ'), (27, '天水市', 'TS'), (27, '敦煌市', 'DH'),
(28, '西宁市', 'XN'), (28, '格尔木市', 'GEM'), (28, '海东市', 'HD'),
(29, '银川市', 'YC'), (29, '石嘴山市', 'SZS'), (29, '中卫市', 'ZW'),
(30, '乌鲁木齐市', 'WLMQ'), (30, '喀什市', 'KS'), (30, '伊宁市', 'YN'), (30, '吐鲁番市', 'TLF'),
(31, '呼和浩特市', 'HHHT'), (31, '包头市', 'BT'), (31, '鄂尔多斯市', 'EEDS'), (31, '赤峰市', 'CF'),
(32, '香港', 'HK'),
(33, '澳门', 'MO'),
(34, '台北市', 'TP'), (34, '高雄市', 'KS'), (34, '台中市', 'TC');

-- aqi 测试数据（标准6级）
INSERT INTO aqi (chinese_explain, aqi_explain, color, health_impact, take_steps, so2_min, so2_max, co_min, co_max, spm_min, spm_max) VALUES
('优',        'Good',                                  '#00e400', '空气质量令人满意，基本无空气污染', '各类人群可正常活动', 0,   50,  0,   50,  0,   50),
('良',        'Fair',                                  '#ffff00', '空气质量可接受，某些污染物可能对极少数敏感人群有较弱影响', '极少数敏感人群应减少户外活动', 51,  100, 51,  100, 51,  100),
('轻度污染',   'Unhealthy for Sensitive Groups',         '#ff7e00', '易感人群症状有轻度加剧，健康人群出现刺激症状', '儿童、老年人及心脏病、呼吸系统疾病患者应减少长时间、高强度的户外锻炼', 101, 150, 101, 150, 101, 150),
('中度污染',   'Unhealthy',                             '#ff0000', '进一步加剧易感人群症状，可能对健康人群心脏、呼吸系统有影响', '儿童、老年人及心脏病、呼吸系统疾病患者避免长时间、高强度的户外锻炼，一般人群适量减少户外运动', 151, 200, 151, 200, 151, 200),
('重度污染',   'Very Unhealthy',                         '#99004c', '心脏病和肺病患者症状显著加剧，运动耐受力降低，健康人群普遍出现症状', '儿童、老年人及心脏病、肺病患者应停留在室内，停止户外运动，一般人群减少户外运动', 201, 300, 201, 300, 201, 300),
('严重污染',   'Hazardous',                             '#7e0023', '健康人群运动耐受力降低，有明显强烈症状，提前出现某些疾病', '儿童、老年人和病人应当停留在室内，避免体力消耗，一般人群避免户外活动', 301, 999, 301, 999, 301, 999);

-- admins 测试数据
INSERT INTO admins (admin_code, username, password, name, role) VALUES
('admin',   'admin',   'admin123', '系统管理员', 'ADMIN'),
('operator','operator','op123',    '运营人员',   'OPERATOR');

-- aqi_feedback 测试数据
INSERT INTO aqi_feedback (tel_id, province_id, city_id, estimated_grade, af_date, state) VALUES
('13800138001', 7, 14, 1, '2026-06-01', 0),  -- 辽宁/沈阳(province7, city14)
('13800138002', 7, 15, 2, '2026-06-02', 1),  -- 辽宁/大连(province7, city15)
('13800138003', 10, 26, 3, '2026-06-03', 2), -- 江苏/南京(province10, city26)
('13800138001', 15, 47, 1, '2026-06-04', 0), -- 山东/济南(province15, city47)
('13800138002', 19, 64, 2, '2026-06-05', 1); -- 广东/广州(province19, city64)

-- grid_member 测试数据
INSERT INTO grid_member (name, phone, password, province_id, city_id, role) VALUES
('王工', '13900139001', '123456', 7, 14, '网格员'),   -- 辽宁/沈阳
('李工', '13900139002', '123456', 7, 15, '网格员'),   -- 辽宁/大连
('赵工', '13900139003', '123456', 10, 26, '网格员'),  -- 江苏/南京
('孙工', '13900139004', '123456', 15, 47, '网格员'); -- 山东/济南
