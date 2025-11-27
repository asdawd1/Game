/*
 Navicat Premium Data Transfer

 Source Server         : gjy
 Source Server Type    : MySQL
 Source Server Version : 80017
 Source Host           : localhost:3306
 Source Schema         : game

 Target Server Type    : MySQL
 Target Server Version : 80017
 File Encoding         : 65001

 Date: 27/06/2025 18:24:28
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for games
-- ----------------------------
DROP TABLE IF EXISTS `games`;
CREATE TABLE `games`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '游戏编号',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '游戏名字',
  `author` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '开发者',
  `type` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '游戏类型',
  `content` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '游戏简介',
  `img` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '游戏图标',
  `rating` double(255, 2) NULL DEFAULT NULL COMMENT '游戏评分',
  `price` double(255, 2) NULL DEFAULT NULL COMMENT '游戏售价',
  `background` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '背景图片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of games
-- ----------------------------
INSERT INTO `games` VALUES (1, '菜市场模拟器', 'Alcedo', '休闲', '老东西告别996，来当个快乐的菜贩子吧！在《菜市场模拟器》中体验一个充满烟火气的菜市场！从采购新鲜食材到布置温馨的摊位，再到管理你的小店，乐趣多多！种植、养殖、管理、销售，想体验一把当老板的滋味吗？还可以和好友一起玩！【现已支持1-4人游玩】', '/img/菜市场模拟器.jpg', 0.50, 48.00, '菜市场背景.jpg');
INSERT INTO `games` VALUES (2, '星露谷物语', 'ConcernedApe', '休闲娱乐', '你继承了你爷爷在星露谷留下的老旧农场。带着爷爷留下的残旧工具和几枚硬币开始了你的新生活。你能适应这小镇上的生活并且将这个杂草丛生的老旧农场变成一个繁荣的家吗？', '/img/星露谷物语.jpg', 4.50, 88.00, '星露谷背景.jpg');
INSERT INTO `games` VALUES (3, 'My Bully Is My Lover', 'Niichan', '视觉小说', '我不知道命运会不会几个小时之后就把你从我身边夺走，但如果我们只剩下几个小时的时间相处的话，我绝对不想用这种方式结束。', '/img/3.jpg', 5.00, 198.00, 'Amy.jpg');
INSERT INTO `games` VALUES (4, '求生之路 2', '测试用', '动作', '让大家翘首以盼的的《求生之路 2》（L4D2）以僵尸大灾难为背景，是 2008 年最受欢迎且屡获殊荣的合作游戏《求生之路》的续集。这个第一人称射击恐怖合作动作游戏将带领玩家和好友穿过美国南部的城市、沼泽和墓地，从萨凡纳到新奥尔良，沿途经过五个漫长的战役。玩家将扮演四名新生还者中的一名', '/img/求生之路 2.jpg', 2.50, 188.00, '求生之路背景.jpg');
INSERT INTO `games` VALUES (5, 'Chained Together', 'Anegar Games', '合作', '从地狱的深渊，与你的朋友们一起被链锁攀登穿过多样的世界。无论是单打独斗还是合作，努力到达顶峰，并发现那里等待着你的是什么.', '/img/嘻嘻.jpg', 3.50, 200.00, '1背景.jpg');
INSERT INTO `games` VALUES (6, '怪物猎人崛起', '卡普空', '动作', '无论是单人游玩还是多人游玩都带来无比乐趣的《MONSTER HUNTER RISE》本篇及其超大型扩张内容《MONSTER HUNTER RISE: SUNBREAK》的体验版登场！ 从基础到实践，共有7个任务可供游玩。 来体验《SUNBREAK》中的新要素，以及镰鼬龙王、河童蛙、电龙和爵银龙的讨伐任务吧！', '/img/怪物猎人.jpg', 3.60, 260.00, '怪物猎人背景.jpg');
INSERT INTO `games` VALUES (7, '荒野大镖客', 'R星', '生活模拟', 'Red Dead Redemption 2 已荣获超过 175 项年度游戏奖项且获得超过 250 个满分评价，游戏中述说亚瑟·摩根和声名狼藉的范德林德帮派的传奇故事，体验在 19 世纪的最后岁月里横跨美国的亡命之旅。除此之外，还可免费享受 Red Dead 在线模式中与众多玩家共享的逼真世界', '/img/大表哥.jpg', 5.00, 325.00, '大表哥背景.jpg');
INSERT INTO `games` VALUES (23, '人类一败涂地', 'No Brakes Games ', '合作', '《人类一败涂地》是一款轻松搞笑的沙雕游戏，游戏的场景发生在飘渺的梦境之中。玩家既可以单机自闭，也可以最多八人联机一起欢畅。游戏支持的创意工坊，还可以让大家免费玩到不计其数的高质量玩家关卡和皮肤。游戏支持中文。\r\n', '/img/1750989207674_Snipaste_2025-06-26_23-42-46.png', 3.70, 350.00, NULL);

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `email` varchar(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `register_date` datetime(0) NOT NULL,
  `role` varchar(20) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT 'user',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE,
  UNIQUE INDEX `email`(`email`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'wzc123', '123456', '1502696029@qq.com', '2025-06-26 11:14:57', 'user');
INSERT INTO `users` VALUES (2, 'xiaofan', '123456', '114514@114514', '2025-06-26 14:58:10', 'user');

-- ----------------------------
-- Table structure for users_copy1
-- ----------------------------
DROP TABLE IF EXISTS `users_copy1`;
CREATE TABLE `users_copy1`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `email` varchar(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `role` varchar(20) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT 'user',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE,
  UNIQUE INDEX `email`(`email`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users_copy1
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
