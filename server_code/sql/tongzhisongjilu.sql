--
-- 表结构：tongzhisongjilu（通知发送记录）
--

DROP TABLE IF EXISTS `tongzhisongjilu`;
CREATE TABLE `tongzhisongjilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tongzhibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '通知编号',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `shouji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机',
  `yishengzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '医生账号',
  `songjizhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待发送' COMMENT '发送状态（待发送、发送成功、发送失败、重试中）',
  `chongshicishu` int(11) DEFAULT 0 COMMENT '重试次数',
  `zuichongsongshijian` datetime DEFAULT NULL COMMENT '最近重试时间',
  `songjineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '发送内容',
  `cuowuxinxi` longtext COLLATE utf8mb4_unicode_ci COMMENT '错误信息',
  `songjishijian` datetime DEFAULT NULL COMMENT '发送时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知发送记录';
