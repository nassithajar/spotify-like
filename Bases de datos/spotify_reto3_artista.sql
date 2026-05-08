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
-- Table structure for table `artista`
--

DROP TABLE IF EXISTS `artista`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `artista` (
  `id_artista` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `imagen` varchar(255) DEFAULT NULL,
  `genero` varchar(50) NOT NULL,
  `descripcion` text,
  `tipo` enum('MUSICO','PODCASTER') NOT NULL,
  `tipo_musico` enum('SOLISTA','GRUPO') DEFAULT NULL,
  PRIMARY KEY (`id_artista`),
  KEY `idx_artista_nombre` (`nombre`),
  KEY `idx_artista_tipo` (`tipo`),
  KEY `idx_artista_genero` (`genero`),
  CONSTRAINT `artista_chk_1` CHECK ((((`tipo` = _utf8mb4'MUSICO') and (`tipo_musico` is not null)) or ((`tipo` = _utf8mb4'PODCASTER') and (`tipo_musico` is null))))
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `artista`
--

LOCK TABLES `artista` WRITE;
/*!40000 ALTER TABLE `artista` DISABLE KEYS */;
INSERT INTO `artista` VALUES (4,'Aitana','aitana.jpg','Pop','Cantante española','MUSICO','SOLISTA'),(5,'C. Tangana','tangana.jpg','Urbano','Rapero español','MUSICO','SOLISTA'),(6,'Dua Lipa','dualipa.jpg','Pop','Cantante británica','MUSICO','SOLISTA'),(7,'Billie Eilish','billie.jpg','Alternative','Cantante estadounidense','MUSICO','SOLISTA'),(11,'Berri Txarrak','berri.jpg','Rock','Grupo vasco','MUSICO','GRUPO'),(16,'Tech Podcast','tech.jpg','Tecnología','Podcast tech','PODCASTER',NULL),(17,'Comedia Sin Filtro','comedia.jpg','Comedia','Podcast humor','PODCASTER',NULL),(18,'Historia Viva','historia.jpg','Historia','Podcast historia','PODCASTER',NULL),(19,'Cinephiles','cine.jpg','Cine','Podcast cine','PODCASTER',NULL),(20,'Deportes Extremos','deportes.jpg','Deportes','Podcast deportes','PODCASTER',NULL),(22,'Bizarrap','bizarrap.jpg','Electrónica','Invitado','MUSICO','SOLISTA'),(23,'Duki','dukirapper.jpg','Trap','Invitado','MUSICO','SOLISTA');
/*!40000 ALTER TABLE `artista` ENABLE KEYS */;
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
