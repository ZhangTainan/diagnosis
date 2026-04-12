-- MySQL dump 10.13  Distrib 8.0.19, for Win64 (x86_64)
--
-- Host: localhost    Database: diagnosis
-- ------------------------------------------------------
-- Server version	8.4.5

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `appointment`
--

DROP TABLE IF EXISTS `appointment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `appointment` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `patient_id` bigint NOT NULL COMMENT '患者ID',
  `doctor_id` bigint NOT NULL COMMENT '医生ID',
  `schedule_id` bigint NOT NULL COMMENT '排班ID',
  `appointment_no` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '预约编号',
  `appointment_date` date NOT NULL COMMENT '预约日期',
  `time_slot` varchar(10) NOT NULL COMMENT '时间段(1-上午 2-下午 3-晚上)',
  `status` varchar(10) NOT NULL COMMENT '状态(0-已取消 1-待就诊 2-已完成 3-已过期)',
  `symptoms` text COMMENT '症状描述',
  `diagnosis` text COMMENT '诊断结果',
  `prescription` text COMMENT '处方',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_patient_schedule` (`patient_id`,`schedule_id`),
  KEY `idx_patient_id` (`patient_id`),
  KEY `idx_doctor_id` (`doctor_id`),
  KEY `idx_schedule_id` (`schedule_id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `appointment`
--

LOCK TABLES `appointment` WRITE;
/*!40000 ALTER TABLE `appointment` DISABLE KEYS */;
INSERT INTO `appointment` VALUES (7,5,2,2,'9e2d9c55-c929-4e2a-a8a2-f5350af851d1','2025-07-25','下午','已完成','234','234','草酸艾斯西酞普兰','2025-07-27 20:54:01','2025-07-31 23:38:54'),(13,5,3,3,'db026d36-962e-46c1-a49f-1e601bda70da','2025-07-09','晚上','待就诊',NULL,NULL,NULL,'2025-08-01 00:24:06','2025-08-01 00:24:06');
/*!40000 ALTER TABLE `appointment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `appointment_vo`
--

DROP TABLE IF EXISTS `appointment_vo`;
/*!50001 DROP VIEW IF EXISTS `appointment_vo`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `appointment_vo` AS SELECT 
 1 AS `id`,
 1 AS `doctor_id`,
 1 AS `doctor_phone`,
 1 AS `doctor_name`,
 1 AS `department_name`,
 1 AS `patient_id`,
 1 AS `patient_phone`,
 1 AS `patient_id_card`,
 1 AS `patient_name`,
 1 AS `schedule_id`,
 1 AS `appointment_no`,
 1 AS `appointment_date`,
 1 AS `time_slot`,
 1 AS `status`,
 1 AS `symptoms`,
 1 AS `diagnosis`,
 1 AS `prescription`,
 1 AS `create_time`,
 1 AS `update_time`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `department`
--

DROP TABLE IF EXISTS `department`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `department` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL COMMENT '科室名称',
  `description` text COMMENT '科室描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `department`
--

LOCK TABLES `department` WRITE;
/*!40000 ALTER TABLE `department` DISABLE KEYS */;
INSERT INTO `department` VALUES (1,'神经内科','神经系统疾病专科','2025-07-24 23:20:48','2025-07-24 23:20:48'),(2,'放射科','CT、X光片','2025-07-26 22:36:34','2025-07-26 22:36:34'),(3,'检验科','检测血液、尿液、精液等','2025-07-26 23:36:52','2025-07-26 23:36:52');
/*!40000 ALTER TABLE `department` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `doctor`
--

DROP TABLE IF EXISTS `doctor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `doctor` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `phone` varchar(11) NOT NULL COMMENT '关联用户ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `gender` varchar(100) DEFAULT NULL,
  `department_id` bigint NOT NULL COMMENT '科室ID',
  `title` varchar(50) DEFAULT NULL COMMENT '职称',
  `specialty` varchar(255) DEFAULT NULL COMMENT '专长',
  `introduction` text COMMENT '医生介绍',
  `work_experience` text COMMENT '工作经验',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_user_id` (`phone`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `doctor`
--

LOCK TABLES `doctor` WRITE;
/*!40000 ALTER TABLE `doctor` DISABLE KEYS */;
INSERT INTO `doctor` VALUES (2,'10000123','李四','男',2,'副主任医师','X射线','高级放射科医师','广东省人民医院任职10年','2025-07-26 23:32:06','2025-07-26 23:32:06'),(3,'20000123','王伟','男',3,'专家','血红蛋白检测','检验科专家','协和医院主任医师','2025-07-27 14:22:35','2025-07-27 14:22:35');
/*!40000 ALTER TABLE `doctor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `doctor_vo`
--

DROP TABLE IF EXISTS `doctor_vo`;
/*!50001 DROP VIEW IF EXISTS `doctor_vo`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `doctor_vo` AS SELECT 
 1 AS `id`,
 1 AS `phone`,
 1 AS `name`,
 1 AS `gender`,
 1 AS `department_id`,
 1 AS `department_name`,
 1 AS `department_description`,
 1 AS `title`,
 1 AS `specialty`,
 1 AS `introduction`,
 1 AS `work_experience`,
 1 AS `create_time`,
 1 AS `update_time`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `medicine`
--

DROP TABLE IF EXISTS `medicine`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `medicine` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL COMMENT '药品名称',
  `specification` varchar(100) DEFAULT NULL COMMENT '规格',
  `unit` varchar(20) DEFAULT NULL COMMENT '单位',
  `price` decimal(10,2) DEFAULT NULL COMMENT '价格',
  `stock` int DEFAULT '0' COMMENT '库存',
  `description` text COMMENT '药品说明',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `medicine`
--

LOCK TABLES `medicine` WRITE;
/*!40000 ALTER TABLE `medicine` DISABLE KEYS */;
INSERT INTO `medicine` VALUES (1,'草酸艾斯西酞普兰','50mg','片',23.50,50,'治疗抑郁症','2025-07-24 15:55:51','2025-07-24 15:55:51'),(2,'盐酸舍曲林片','10mg','片',30.00,10,'治疗抑郁症和焦虑症状','2025-07-26 22:54:07','2025-07-26 22:54:07');
/*!40000 ALTER TABLE `medicine` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `patient`
--

DROP TABLE IF EXISTS `patient`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `patient` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '患者ID',
  `id_card` varchar(18) DEFAULT NULL COMMENT '身份证号',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `name` varchar(50) DEFAULT NULL COMMENT '患者姓名',
  `gender` varchar(10) DEFAULT NULL COMMENT '性别',
  `age` varchar(10) DEFAULT NULL COMMENT '年龄',
  `address` varchar(255) DEFAULT NULL COMMENT '住址',
  `medical_history` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '病史',
  `allergy_history` text COMMENT '过敏史',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_id_card` (`id_card`),
  KEY `idx_phone` (`phone`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='患者信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `patient`
--

LOCK TABLES `patient` WRITE;
/*!40000 ALTER TABLE `patient` DISABLE KEYS */;
INSERT INTO `patient` VALUES (5,'11110123','123','张宏伟','男','19','河南省周口市','抑郁症','酒精过敏','2025-07-27 19:30:40','2025-07-27 19:30:40');
/*!40000 ALTER TABLE `patient` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `schedule`
--

DROP TABLE IF EXISTS `schedule`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `schedule` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `doctor_id` bigint NOT NULL COMMENT '医生ID',
  `work_date` date NOT NULL COMMENT '工作日期',
  `time_slot` varchar(30) NOT NULL COMMENT '时间段(上午、下午、晚上)',
  `max_appointments` int DEFAULT '30' COMMENT '最大预约数',
  `available_appointments` int DEFAULT '30' COMMENT '可用预约数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_doctor_date_slot` (`doctor_id`,`work_date`,`time_slot`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `schedule`
--

LOCK TABLES `schedule` WRITE;
/*!40000 ALTER TABLE `schedule` DISABLE KEYS */;
INSERT INTO `schedule` VALUES (1,2,'2025-07-19','上午',30,0,'2025-07-24 16:03:03','2025-07-27 14:12:34'),(2,2,'2025-07-23','下午',30,23,'2025-07-27 14:06:33','2025-07-27 14:12:34'),(3,3,'2025-07-09','晚上',50,45,'2025-07-27 14:22:53','2025-07-27 14:22:53');
/*!40000 ALTER TABLE `schedule` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `schedule_vo`
--

DROP TABLE IF EXISTS `schedule_vo`;
/*!50001 DROP VIEW IF EXISTS `schedule_vo`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `schedule_vo` AS SELECT 
 1 AS `id`,
 1 AS `doctor_id`,
 1 AS `doctor_name`,
 1 AS `department_name`,
 1 AS `work_date`,
 1 AS `time_slot`,
 1 AS `max_appointments`,
 1 AS `available_appointments`,
 1 AS `create_time`,
 1 AS `update_time`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码(加密存储)',
  `role` varchar(20) NOT NULL COMMENT '角色(admin/doctor/patient)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'admin','123','admin','2025-07-26 06:02:14','2025-07-26 14:50:31'),(16,'10000123','123','doctor','2025-07-26 23:32:06','2025-07-26 23:32:06'),(17,'20000123','123','doctor','2025-07-27 14:22:35','2025-07-27 14:22:35'),(18,'123','123','patient','2025-07-27 19:30:40','2025-07-27 19:30:40');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'diagnosis'
--

--
-- Final view structure for view `appointment_vo`
--

/*!50001 DROP VIEW IF EXISTS `appointment_vo`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `appointment_vo` AS select `a`.`id` AS `id`,`a`.`doctor_id` AS `doctor_id`,`d`.`phone` AS `doctor_phone`,`d`.`name` AS `doctor_name`,`dep`.`name` AS `department_name`,`a`.`patient_id` AS `patient_id`,`p`.`phone` AS `patient_phone`,`p`.`id_card` AS `patient_id_card`,`p`.`name` AS `patient_name`,`a`.`schedule_id` AS `schedule_id`,`a`.`appointment_no` AS `appointment_no`,`a`.`appointment_date` AS `appointment_date`,`a`.`time_slot` AS `time_slot`,`a`.`status` AS `status`,`a`.`symptoms` AS `symptoms`,`a`.`diagnosis` AS `diagnosis`,`a`.`prescription` AS `prescription`,`a`.`create_time` AS `create_time`,`a`.`update_time` AS `update_time` from (((`appointment` `a` left join `doctor` `d` on((`a`.`doctor_id` = `d`.`id`))) left join `department` `dep` on((`d`.`department_id` = `dep`.`id`))) left join `patient` `p` on((`a`.`patient_id` = `p`.`id`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `doctor_vo`
--

/*!50001 DROP VIEW IF EXISTS `doctor_vo`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `doctor_vo` AS select `d`.`id` AS `id`,`d`.`phone` AS `phone`,`d`.`name` AS `name`,`d`.`gender` AS `gender`,`d`.`department_id` AS `department_id`,`dept`.`name` AS `department_name`,`dept`.`description` AS `department_description`,`d`.`title` AS `title`,`d`.`specialty` AS `specialty`,`d`.`introduction` AS `introduction`,`d`.`work_experience` AS `work_experience`,`d`.`create_time` AS `create_time`,`d`.`update_time` AS `update_time` from (`doctor` `d` left join `department` `dept` on((`d`.`department_id` = `dept`.`id`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `schedule_vo`
--

/*!50001 DROP VIEW IF EXISTS `schedule_vo`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `schedule_vo` AS select `s`.`id` AS `id`,`s`.`doctor_id` AS `doctor_id`,`d`.`name` AS `doctor_name`,`dep`.`name` AS `department_name`,`s`.`work_date` AS `work_date`,`s`.`time_slot` AS `time_slot`,`s`.`max_appointments` AS `max_appointments`,`s`.`available_appointments` AS `available_appointments`,`s`.`create_time` AS `create_time`,`s`.`update_time` AS `update_time` from ((`schedule` `s` left join `doctor` `d` on((`s`.`doctor_id` = `d`.`id`))) left join `department` `dep` on((`d`.`department_id` = `dep`.`id`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-08-02 12:56:55
