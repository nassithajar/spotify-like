CREATE DATABASE  IF NOT EXISTS `spotify_reto3` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `spotify_reto3`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: spotify_reto3
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `idioma` varchar(30) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `fecha_nacimiento` date NOT NULL,
  `fecha_registro` date NOT NULL,
  `tipo` enum('FREE','PREMIUM','ADMIN') NOT NULL,
  `fecha_renovacion_premium` date DEFAULT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `username` (`username`),
  KEY `idx_usuario_tipo` (`tipo`),
  KEY `idx_usuario_idioma` (`idioma`),
  CONSTRAINT `usuario_chk_1` CHECK ((((`tipo` = _utf8mb4'PREMIUM') and (`fecha_renovacion_premium` is not null)) or (`tipo` <> _utf8mb4'PREMIUM')))
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Oier','Iturralde','Euskera','oier_premium','123','2000-01-01','2026-05-05','PREMIUM','2027-05-05'),(2,'Ane','Garcia','Castellano','ane_premium','124','1995-05-10','2026-05-05','PREMIUM','2026-11-05'),(3,'Mikel','Lopez','Castellano','mikel_premium','125','1998-03-15','2026-05-05','PREMIUM','2028-05-05'),(4,'Nerea','Sanchez','Euskera','nerea_premium','126','1997-07-22','2026-05-05','PREMIUM','2026-08-05'),(5,'Iker','Fernandez','Castellano','iker_premium','127','1999-12-01','2026-05-05','PREMIUM','2027-05-05'),(6,'Jon','Gomez','Castellano','jon_free','128','2002-07-20','2026-05-05','FREE',NULL),(7,'Maider','Aguirre','Euskera','maider_free','129','2003-11-30','2026-05-05','FREE',NULL),(8,'Ander','Martinez','Castellano','ander_free','1234','2001-09-25','2026-05-05','FREE',NULL),(9,'Leire','Fernandez','Euskera','leire_free','1210','2004-01-05','2026-05-05','FREE',NULL),(10,'Unai','Rodriguez','Castellano','unai_free','1211','2002-04-18','2026-05-05','FREE',NULL),(11,'Admin','Sistema','Castellano','admin','admin123','1990-01-01','2026-05-05','ADMIN',NULL),(12,'Super','Admin','Castellano','superadmin','admin124','1985-06-15','2026-05-05','ADMIN',NULL),(13,'Koldo','Lopez','Español','koldo','123','2000-05-10','2026-05-06','FREE',NULL);
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-08 15:42:29
