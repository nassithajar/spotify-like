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
-- Table structure for table `playlist`
--

DROP TABLE IF EXISTS `playlist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `playlist` (
  `id_playlist` int NOT NULL AUTO_INCREMENT,
  `titulo` varchar(100) NOT NULL,
  `fecha_creacion` date NOT NULL,
  `id_usuario` int NOT NULL,
  PRIMARY KEY (`id_playlist`),
  UNIQUE KEY `uk_playlist_usuario_titulo` (`id_usuario`,`titulo`),
  KEY `idx_playlist_titulo` (`titulo`),
  CONSTRAINT `playlist_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=51 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `playlist`
--

LOCK TABLES `playlist` WRITE;
/*!40000 ALTER TABLE `playlist` DISABLE KEYS */;
INSERT INTO `playlist` VALUES (1,'Top Favoritas','2026-05-05',1),(2,'Rock Vasco','2026-05-05',1),(3,'Urbano Mix','2026-05-05',1),(4,'Para Entrenar','2026-05-05',1),(5,'Chill Out','2026-05-05',1),(6,'Canciones Favoritas','2026-05-05',1),(7,'Lo Nuevo 2024','2026-05-05',1),(8,'Clásicos','2026-05-05',1),(9,'Mujeres en la Música','2026-05-05',2),(10,'Flamenco Pop','2026-05-05',2),(11,'Canciones para llorar','2026-05-05',2),(12,'Happy Morning','2026-05-05',2),(13,'Road Trip','2026-05-05',2),(14,'Trap Latino','2026-05-05',3),(15,'Rock Clásico','2026-05-05',3),(16,'Canciones Mikel','2026-05-05',3),(17,'Euskal Herria','2026-05-05',4),(18,'Pop Español','2026-05-05',4),(19,'International Hits','2026-05-05',5),(20,'Alternative Indie','2026-05-05',5),(21,'Mis Preferidas','2026-05-05',6),(22,'Rock Nacional','2026-05-05',6),(23,'Para Conducir','2026-05-05',6),(24,'Euskal Rock','2026-05-05',7),(25,'Pop Español','2026-05-05',7),(26,'Latino Hits','2026-05-05',7),(27,'Rock Internacional','2026-05-05',8),(28,'Trap','2026-05-05',8),(29,'Favoritas','2026-05-05',9),(30,'Reggaeton Vieja Escuela','2026-05-05',10),(31,'Pop Romántico','2026-05-05',10),(32,'Estudiando','2026-05-05',10),(50,'Favoritas','2026-05-06',13);
/*!40000 ALTER TABLE `playlist` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_free_max_3_playlists` BEFORE INSERT ON `playlist` FOR EACH ROW BEGIN
    DECLARE tipo_usuario VARCHAR(20);
    DECLARE total_playlists INT;
    SELECT tipo INTO tipo_usuario FROM usuario WHERE id_usuario = NEW.id_usuario;
    SELECT COUNT(*) INTO total_playlists FROM playlist WHERE id_usuario = NEW.id_usuario;
    IF tipo_usuario = 'FREE' AND total_playlists >= 3 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Un usuario FREE no puede tener mas de 3 playlists';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-08 15:42:30
