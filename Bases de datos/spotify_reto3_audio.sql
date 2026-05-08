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
-- Table structure for table `audio`
--

DROP TABLE IF EXISTS `audio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audio` (
  `id_audio` int NOT NULL AUTO_INCREMENT,
  `titulo` varchar(100) NOT NULL,
  `duracion` int NOT NULL,
  `imagen` varchar(255) DEFAULT NULL,
  `tipo` enum('CANCION','PODCAST') NOT NULL,
  PRIMARY KEY (`id_audio`),
  KEY `idx_audio_titulo` (`titulo`),
  KEY `idx_audio_tipo` (`tipo`),
  CONSTRAINT `audio_chk_1` CHECK ((`duracion` > 0))
) ENGINE=InnoDB AUTO_INCREMENT=72 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audio`
--

LOCK TABLES `audio` WRITE;
/*!40000 ALTER TABLE `audio` DISABLE KEYS */;
INSERT INTO `audio` VALUES (1,'Punto G',186,'puntog.jpg','CANCION'),(2,'Playa del Inglés',210,'playa.jpg','CANCION'),(3,'Columbia',210,'columbia.jpg','CANCION'),(4,'Vista al Mar',198,'vista.jpg','CANCION'),(5,'Quédate',180,'quedate.jpg','CANCION'),(6,'Luna Llena',200,'luna.jpg','CANCION'),(7,'Sin Señal',195,'sin.jpg','CANCION'),(8,'Domingo',190,'domingo.jpg','CANCION'),(9,'Tití Me Preguntó',240,'titi.jpg','CANCION'),(10,'Moscow Mule',210,'moscow.jpg','CANCION'),(11,'Ojitos Lindos',180,'ojitos.jpg','CANCION'),(12,'Efecto',210,'efecto.jpg','CANCION'),(13,'Where She Goes',210,'where.jpg','CANCION'),(14,'Monaco',240,'monaco.jpg','CANCION'),(15,'Un Preview',220,'preview.jpg','CANCION'),(16,'Safaera',240,'safaera.jpg','CANCION'),(17,'Yo Perreo Sola',180,'perreo.jpg','CANCION'),(18,'SAOKO',180,'saoko.jpg','CANCION'),(19,'Chicken Teriyaki',180,'chicken.jpg','CANCION'),(20,'Bizcochito',150,'bizcochito.jpg','CANCION'),(21,'Malamente',150,'malamente.jpg','CANCION'),(22,'Pienso en tu Mirá',180,'pienso.jpg','CANCION'),(23,'Di Mi Nombre',170,'dinombre.jpg','CANCION'),(24,'Teléfono',180,'telefono.jpg','CANCION'),(25,'Vas a Quedarte',210,'vas.jpg','CANCION'),(26,'Formentera',190,'formentera.jpg','CANCION'),(27,'11 Razones',200,'11razonesc.jpg','CANCION'),(28,'Zertarako Amestu',210,'zertarako.jpg','CANCION'),(29,'Euli baten hegaldiak',240,'euli.jpg','CANCION'),(30,'Ostadar koloreak',200,'ostadar.jpg','CANCION'),(31,'Haria',220,'haria_cancion.jpg','CANCION'),(32,'My Universe',210,'myuniverse.jpg','CANCION'),(33,'Higher Power',190,'higher.jpg','CANCION'),(34,'Let Somebody Go',240,'letsomebody.jpg','CANCION'),(35,'Hymn for the Weekend',210,'hymn.jpg','CANCION'),(36,'Adventure of a Lifetime',250,'adventure.jpg','CANCION'),(37,'Enemy',200,'enemy.jpg','CANCION'),(38,'Follow You',180,'follow.jpg','CANCION'),(39,'Wrecked',240,'wrecked.jpg','CANCION'),(40,'Believer',210,'believer.jpg','CANCION'),(41,'Thunder',180,'thunder.jpg','CANCION'),(42,'Tech - ChatGPT y futuro IA',1800,'chatgpt.jpg','PODCAST'),(43,'Tech - Ciberseguridad 2025',2100,'ciberseguridad.jpg','PODCAST'),(44,'Tech - Blockchain y NFTs',2000,'blockchain.jpg','PODCAST'),(45,'Tech - Metaverso',1900,'metaverso.jpg','PODCAST'),(46,'Comedia - Episodio 10',1500,'comedia10.jpg','PODCAST'),(47,'Comedia - Episodio 11',1800,'comedia11.jpg','PODCAST'),(48,'Comedia - Especial Navidad',2000,'comedia_nav.jpg','PODCAST'),(49,'Historia - Roma Imperial',2400,'roma.jpg','PODCAST'),(50,'Historia - Antiguo Egipto',2100,'egipto.jpg','PODCAST'),(51,'Historia - Grecia Clásica',2300,'grecia.jpg','PODCAST'),(52,'Historia - La Conquista de América',2500,'america.jpg','PODCAST'),(53,'Cine - Dune 2',2700,'dune.jpg','PODCAST'),(54,'Cine - Oppenheimer',3000,'oppenheimer.jpg','PODCAST'),(55,'Cine - Barbie',2500,'barbie.jpg','PODCAST'),(56,'Cine - Los mejores estrenos 2024',2200,'estrenos.jpg','PODCAST'),(57,'Deportes - Fútbol: Champions',1800,'champions.jpg','PODCAST'),(58,'Deportes - Baloncesto NBA',1900,'nba.jpg','PODCAST'),(59,'Deportes - Tenis: Wimbledon',1700,'wimbledon.jpg','PODCAST'),(60,'Oreka',210,'berri_oreka.jpg','CANCION'),(61,'Jaio Musika Hil',230,'berri_jaio_song.jpg','CANCION'),(62,'Lunch',180,'billie_lunch.jpg','CANCION'),(63,'Birds of a Feather',210,'billie_birds.jpg','CANCION'),(64,'Session 52',200,'bizarrap_52.jpg','CANCION'),(65,'Session 53',215,'bizarrap_53.jpg','CANCION'),(66,'Levitating',203,'dualipa_levitating.jpg','CANCION'),(67,'Physical',193,'dualipa_physical.jpg','CANCION'),(68,'Malbec',190,'duki_malbec.jpg','CANCION'),(69,'Cascada',205,'duki_cascada.jpg','CANCION'),(70,'Tú Me Dejaste De Querer',198,'tangana_tu.jpg','CANCION'),(71,'Demasiadas Mujeres',175,'tangana_mujeres.jpg','CANCION');
/*!40000 ALTER TABLE `audio` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-08 15:42:28
