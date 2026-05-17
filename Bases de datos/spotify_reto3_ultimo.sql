CREATE DATABASE  IF NOT EXISTS `spotify_reto3` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `spotify_reto3`;
-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: spotify_reto3
-- ------------------------------------------------------
-- Server version	8.0.41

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
-- Table structure for table `album`
--

DROP TABLE IF EXISTS `album`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `album` (
  `id_album` int NOT NULL AUTO_INCREMENT,
  `titulo` varchar(100) NOT NULL,
  `genero` varchar(50) NOT NULL,
  `descripcion` text,
  `anio_publicacion` int NOT NULL,
  `imagen_portada` varchar(255) DEFAULT NULL,
  `id_artista` int NOT NULL,
  PRIMARY KEY (`id_album`),
  KEY `id_artista` (`id_artista`),
  KEY `idx_album_titulo` (`titulo`),
  KEY `idx_album_genero` (`genero`),
  CONSTRAINT `album_ibfk_1` FOREIGN KEY (`id_artista`) REFERENCES `artista` (`id_artista`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=41 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `album`
--

LOCK TABLES `album` WRITE;
/*!40000 ALTER TABLE `album` DISABLE KEYS */;
INSERT INTO `album` VALUES (8,'Alpha','Pop','Álbum',2019,'aitana_alpha.jpg',4),(18,'Jaio.Musika.Hil','Rock','Album de Berri Txarrak',2005,'berri_jaio.jpg',11),(19,'Hit Me Hard and Soft','Pop','Album de Billie Eilish',2024,'billie_hitme.jpg',7),(20,'BZRP Music Sessions','Urbano','Album de Bizarrap',2023,'bizarrap_sessions.jpg',22),(22,'Future Nostalgia','Pop','Album de Dua Lipa',2020,'dualipa_future.jpg',6),(23,'Desde el Fin del Mundo','Trap','Album de Duki',2021,'duki_finmundo.jpg',23),(25,'El Madrileño','Alternativo','Album de C. Tangana',2021,'tangana_madrileno.jpg',5);
/*!40000 ALTER TABLE `album` ENABLE KEYS */;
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
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_album_solo_musico_ins` BEFORE INSERT ON `album` FOR EACH ROW BEGIN
    DECLARE tipo_art VARCHAR(20);
    SELECT tipo INTO tipo_art FROM artista WHERE id_artista = NEW.id_artista;
    IF tipo_art <> 'MUSICO' THEN SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'El autor de un album debe ser un MUSICO'; END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_album_solo_musico_upd` BEFORE UPDATE ON `album` FOR EACH ROW BEGIN
    DECLARE tipo_art VARCHAR(20);
    SELECT tipo INTO tipo_art FROM artista WHERE id_artista = NEW.id_artista;
    IF tipo_art <> 'MUSICO' THEN SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'El autor de un album debe ser un MUSICO'; END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `anuncio`
--

DROP TABLE IF EXISTS `anuncio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `anuncio` (
  `id_anuncio` int NOT NULL AUTO_INCREMENT,
  `titulo` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `imagen` varchar(255) DEFAULT NULL,
  `archivo_audio` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_anuncio`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `anuncio`
--

LOCK TABLES `anuncio` WRITE;
/*!40000 ALTER TABLE `anuncio` DISABLE KEYS */;
INSERT INTO `anuncio` VALUES (3,'Coca Cola','Disfruta el momento con Coca Cola','coca.jpg','coca.mp3'),(4,'Nike','Just Do It','nike.jpg','nike.mp3');
/*!40000 ALTER TABLE `anuncio` ENABLE KEYS */;
UNLOCK TABLES;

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
  `anio_inicio` int DEFAULT NULL,
  `descripcion` text,
  `tipo` enum('MUSICO','PODCASTER') NOT NULL,
  `tipo_musico` enum('SOLISTA','GRUPO') DEFAULT NULL,
  PRIMARY KEY (`id_artista`),
  KEY `idx_artista_nombre` (`nombre`),
  KEY `idx_artista_tipo` (`tipo`),
  KEY `idx_artista_genero` (`genero`),
  CONSTRAINT `artista_chk_1` CHECK ((((`tipo` = _utf8mb4'MUSICO') and (`tipo_musico` is not null)) or ((`tipo` = _utf8mb4'PODCASTER') and (`tipo_musico` is null))))
) ENGINE=InnoDB AUTO_INCREMENT=37 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `artista`
--

LOCK TABLES `artista` WRITE;
/*!40000 ALTER TABLE `artista` DISABLE KEYS */;
INSERT INTO `artista` VALUES (4,'Aitana','aitana.jpg','Pop',2018,'Cantante española','MUSICO','SOLISTA'),(5,'C. Tangana','tangana.jpg','Urbano',2016,'Rapero español','MUSICO','SOLISTA'),(6,'Dua Lipa','dualipa.jpg','Pop',2015,'Cantante británica','MUSICO','SOLISTA'),(7,'Billie Eilish','billie.jpg','Alternative',2016,'Cantante estadounidense','MUSICO','SOLISTA'),(11,'Berri Txarrak','berri.jpg','Rock',1994,'Grupo vasco','MUSICO','GRUPO'),(16,'Tech Podcast','tech.jpg','Tecnología',2020,'Podcast tech','PODCASTER',NULL),(17,'Comedia Sin Filtro','comedia.jpg','Comedia',2019,'Podcast humor','PODCASTER',NULL),(18,'Historia Viva','historia.jpg','Historia',2018,'Podcast historia','PODCASTER',NULL),(19,'Cinephiles','cine.jpg','Cine',2021,'Podcast cine','PODCASTER',NULL),(20,'Deportes Extremos','deportes.jpg','Deportes',2020,'Podcast deportes','PODCASTER',NULL),(22,'Bizarrap','bizarrap.jpg','Electrónica',2017,'Invitado','MUSICO','SOLISTA'),(23,'Duki','dukirapper.jpg','Trap',2016,'Invitado','MUSICO','SOLISTA');
/*!40000 ALTER TABLE `artista` ENABLE KEYS */;
UNLOCK TABLES;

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
  `archivo_audio` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_audio`),
  KEY `idx_audio_titulo` (`titulo`),
  KEY `idx_audio_tipo` (`tipo`),
  CONSTRAINT `audio_chk_1` CHECK ((`duracion` > 0))
) ENGINE=InnoDB AUTO_INCREMENT=76 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audio`
--

LOCK TABLES `audio` WRITE;
/*!40000 ALTER TABLE `audio` DISABLE KEYS */;
INSERT INTO `audio` VALUES (1,'Punto G',186,'puntog.jpg','CANCION','alanajordan-walk-of-shame-361472.mp3'),(2,'Playa del Inglés',210,'playa.jpg','CANCION','ambientaudiovision-coverless-book-lofi-186307.mp3'),(3,'Columbia',210,'columbia.jpg','CANCION','audiodollar-djent-326472.mp3'),(4,'Vista al Mar',198,'vista.jpg','CANCION','chinmayawasthi-hold-me-tight-278286.mp3'),(5,'Quédate',180,'quedate.jpg','CANCION','clavier-music-calm-ambient-piano-264620.mp3'),(6,'Luna Llena',200,'luna.jpg','CANCION','dmsoundworks-bounce_bad-bunny-x-j-balvin-x-anuel-aa-typebeat-405525.mp3'),(7,'Sin Señal',195,'sin.jpg','CANCION','hasenchat-i-blame-you-2025-hiphop-remake-1-436895.mp3'),(8,'Domingo',190,'domingo.jpg','CANCION','JdM-Official-In-My-Bed.mp3'),(9,'Tití Me Preguntó',240,'titi.jpg','CANCION','lttmedia-little-dolphin-fin-274776.mp3'),(10,'Moscow Mule',210,'moscow.jpg','CANCION','musiclaundry-khwaab-ka-musafir-romantic-hindi-song-ai-music-original-lyrics-477286.mp3'),(11,'Ojitos Lindos',180,'ojitos.jpg','CANCION','ruiz-frank-ocean-type-beat-346699.mp3'),(12,'Efecto',210,'efecto.jpg','CANCION','suryanata-noctilucent-circuit-406493.mp3'),(13,'Where She Goes',210,'where.jpg','CANCION','u_tb5l28tvgs-raghav-raj-lyrical-english-447685.mp3'),(14,'Monaco',240,'monaco.jpg','CANCION','ambientaudiovision-coverless-book-lofi-186307.mp3'),(15,'Un Preview',220,'preview.jpg','CANCION',NULL),(16,'Safaera',240,'safaera.jpg','CANCION',NULL),(17,'Yo Perreo Sola',180,'perreo.jpg','CANCION',NULL),(18,'SAOKO',180,'saoko.jpg','CANCION',NULL),(19,'Chicken Teriyaki',180,'chicken.jpg','CANCION',NULL),(20,'Bizcochito',150,'bizcochito.jpg','CANCION',NULL),(21,'Malamente',150,'malamente.jpg','CANCION',NULL),(22,'Pienso en tu Mirá',180,'pienso.jpg','CANCION',NULL),(23,'Di Mi Nombre',170,'dinombre.jpg','CANCION',NULL),(24,'Teléfono',180,'telefono.jpg','CANCION','ambientaudiovision-coverless-book-lofi-186307.mp3'),(25,'Vas a Quedarte',210,'vas.jpg','CANCION','clavier-music-calm-ambient-piano-264620.mp3'),(26,'Formentera',190,'formentera.jpg','CANCION',NULL),(27,'11 Razones',200,'11razonesc.jpg','CANCION',NULL),(28,'Zertarako Amestu',210,'zertarako.jpg','CANCION',NULL),(29,'Euli baten hegaldiak',240,'euli.jpg','CANCION',NULL),(30,'Ostadar koloreak',200,'ostadar.jpg','CANCION',NULL),(31,'Haria',220,'haria_cancion.jpg','CANCION',NULL),(32,'My Universe',210,'myuniverse.jpg','CANCION',NULL),(33,'Higher Power',190,'higher.jpg','CANCION',NULL),(34,'Let Somebody Go',240,'letsomebody.jpg','CANCION',NULL),(35,'Hymn for the Weekend',210,'hymn.jpg','CANCION',NULL),(36,'Adventure of a Lifetime',250,'adventure.jpg','CANCION',NULL),(37,'Enemy',200,'enemy.jpg','CANCION',NULL),(38,'Follow You',180,'follow.jpg','CANCION',NULL),(39,'Wrecked',240,'wrecked.jpg','CANCION',NULL),(40,'Believer',210,'believer.jpg','CANCION',NULL),(41,'Thunder',180,'thunder.jpg','CANCION',NULL),(42,'Tech - ChatGPT y futuro IA',1800,'chatgpt.jpg','PODCAST','gente.mp3'),(43,'Tech - Ciberseguridad 2025',2100,'ciberseguridad.jpg','PODCAST','educacion.mp3'),(44,'Tech - Blockchain y NFTs',2000,'blockchain.jpg','PODCAST','noticia.mp3'),(45,'Tech - Metaverso',1900,'metaverso.jpg','PODCAST','social.mp3'),(46,'Comedia - Episodio 10',1500,'comedia10.jpg','PODCAST','comedia.mp3'),(47,'Comedia - Episodio 11',1800,'comedia11.jpg','PODCAST','koko.mp3'),(48,'Comedia - Especial Navidad',2000,'comedia_nav.jpg','PODCAST','mimi.mp3'),(49,'Historia - Roma Imperial',2400,'roma.jpg','PODCAST','historia.mp3'),(50,'Historia - Antiguo Egipto',2100,'egipto.jpg','PODCAST','animales.mp3'),(51,'Historia - Grecia Clásica',2300,'grecia.jpg','PODCAST','educacion.mp3'),(52,'Historia - La Conquista de América',2500,'america.jpg','PODCAST','gente.mp3'),(53,'Cine - Dune 2',2700,'dune.jpg','PODCAST','imaginacion.mp3'),(54,'Cine - Oppenheimer',3000,'oppenheimer.jpg','PODCAST','social.mp3'),(55,'Cine - Barbie',2500,'barbie.jpg','PODCAST','comedia.mp3'),(56,'Cine - Los mejores estrenos 2024',2200,'estrenos.jpg','PODCAST','noticia.mp3'),(57,'Deportes - Fútbol: Champions',1800,'champions.jpg','PODCAST','sport.mp3'),(58,'Deportes - Baloncesto NBA',1900,'nba.jpg','PODCAST','trabajo.mp3'),(59,'Deportes - Tenis: Wimbledon',1700,'wimbledon.jpg','PODCAST','sport.mp3'),(60,'Oreka',210,'berri_oreka.jpg','CANCION','ruiz-frank-ocean-type-beat-346699.mp3'),(61,'Jaio Musika Hil',230,'berri_jaio_song.jpg','CANCION','audiodollar-djent-326472.mp3'),(62,'Lunch',180,'billie_lunch.jpg','CANCION','alanajordan-walk-of-shame-361472.mp3'),(63,'Birds of a Feather',210,'billie_birds.jpg','CANCION','lttmedia-little-dolphin-fin-274776.mp3'),(64,'Session 52',200,'bizarrap_52.jpg','CANCION','dmsoundworks-bounce_bad-bunny-x-j-balvin-x-anuel-aa-typebeat-405525.mp3'),(65,'Session 53',215,'bizarrap_53.jpg','CANCION','u_tb5l28tvgs-raghav-raj-lyrical-english-447685.mp3'),(66,'Levitating',203,'dualipa_levitating.jpg','CANCION','JdM-Official-In-My-Bed.mp3'),(67,'Physical',193,'dualipa_physical.jpg','CANCION','suryanata-noctilucent-circuit-406493.mp3'),(68,'Malbec',190,'duki_malbec.jpg','CANCION','JdM-Official-In-My-Bed.mp3'),(69,'Cascada',205,'duki_cascada.jpg','CANCION','musiclaundry-khwaab-ka-musafir-romantic-hindi-song-ai-music-original-lyrics-477286.mp3'),(70,'Tú Me Dejaste De Querer',198,'tangana_tu.jpg','CANCION','chinmayawasthi-hold-me-tight-278286.mp3'),(71,'Demasiadas Mujeres',175,'tangana_mujeres.jpg','CANCION','hasenchat-i-blame-you-2025-hiphop-remake-1-436895.mp3');
/*!40000 ALTER TABLE `audio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cancion`
--

DROP TABLE IF EXISTS `cancion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cancion` (
  `id_audio` int NOT NULL,
  `id_album` int NOT NULL,
  PRIMARY KEY (`id_audio`),
  KEY `id_album` (`id_album`),
  CONSTRAINT `cancion_ibfk_1` FOREIGN KEY (`id_audio`) REFERENCES `audio` (`id_audio`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `cancion_ibfk_2` FOREIGN KEY (`id_album`) REFERENCES `album` (`id_album`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cancion`
--

LOCK TABLES `cancion` WRITE;
/*!40000 ALTER TABLE `cancion` DISABLE KEYS */;
INSERT INTO `cancion` VALUES (24,8),(25,8),(60,18),(61,18),(62,19),(63,19),(64,20),(65,20),(66,22),(67,22),(68,23),(69,23),(70,25),(71,25);
/*!40000 ALTER TABLE `cancion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cancion_artista_invitado`
--

DROP TABLE IF EXISTS `cancion_artista_invitado`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cancion_artista_invitado` (
  `id_cancion` int NOT NULL,
  `id_artista` int NOT NULL,
  PRIMARY KEY (`id_cancion`,`id_artista`),
  KEY `id_artista` (`id_artista`),
  CONSTRAINT `cancion_artista_invitado_ibfk_1` FOREIGN KEY (`id_cancion`) REFERENCES `cancion` (`id_audio`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `cancion_artista_invitado_ibfk_2` FOREIGN KEY (`id_artista`) REFERENCES `artista` (`id_artista`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cancion_artista_invitado`
--

LOCK TABLES `cancion_artista_invitado` WRITE;
/*!40000 ALTER TABLE `cancion_artista_invitado` DISABLE KEYS */;
/*!40000 ALTER TABLE `cancion_artista_invitado` ENABLE KEYS */;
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
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_invitado_solo_musico` BEFORE INSERT ON `cancion_artista_invitado` FOR EACH ROW BEGIN
    DECLARE tipo_art VARCHAR(20);
    SELECT tipo INTO tipo_art FROM artista WHERE id_artista = NEW.id_artista;
    IF tipo_art <> 'MUSICO' THEN SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Un artista invitado en una cancion debe ser un MUSICO'; END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `favoritos`
--

DROP TABLE IF EXISTS `favoritos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `favoritos` (
  `id_usuario` int NOT NULL,
  `id_cancion` int NOT NULL,
  PRIMARY KEY (`id_usuario`,`id_cancion`),
  KEY `id_cancion` (`id_cancion`),
  CONSTRAINT `favoritos_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `favoritos_ibfk_2` FOREIGN KEY (`id_cancion`) REFERENCES `audio` (`id_audio`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `favoritos`
--

LOCK TABLES `favoritos` WRITE;
/*!40000 ALTER TABLE `favoritos` DISABLE KEYS */;
INSERT INTO `favoritos` VALUES (1,24),(2,24),(4,24),(5,24),(7,24),(10,24),(2,25),(4,25),(6,60);
/*!40000 ALTER TABLE `favoritos` ENABLE KEYS */;
UNLOCK TABLES;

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
) ENGINE=InnoDB AUTO_INCREMENT=60 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `playlist`
--

LOCK TABLES `playlist` WRITE;
/*!40000 ALTER TABLE `playlist` DISABLE KEYS */;
INSERT INTO `playlist` VALUES (1,'Top Favoritas','2026-05-05',1),(2,'Rock Vasco','2026-05-05',1),(3,'Urbano Mix','2026-05-05',1),(4,'Para Entrenar','2026-05-05',1),(5,'Chill Out','2026-05-05',1),(6,'Canciones Favoritas','2026-05-05',1),(7,'Lo Nuevo 2024','2026-05-05',1),(8,'Clásicos','2026-05-05',1),(9,'Mujeres en la Música','2026-05-05',2),(10,'Flamenco Pop','2026-05-05',2),(11,'Canciones para llorar','2026-05-05',2),(12,'Happy Morning','2026-05-05',2),(13,'Road Trip','2026-05-05',2),(14,'Trap Latino','2026-05-05',3),(15,'Rock Clásico','2026-05-05',3),(16,'Canciones Mikel','2026-05-05',3),(17,'Euskal Herria','2026-05-05',4),(18,'Pop Español','2026-05-05',4),(19,'International Hits','2026-05-05',5),(20,'Alternative Indie','2026-05-05',5),(21,'Mis Preferidas','2026-05-05',6),(22,'Rock Nacional','2026-05-05',6),(24,'Euskal Rock','2026-05-05',7),(25,'Pop Español','2026-05-05',7),(26,'Latino Hits','2026-05-05',7),(27,'Rock Internacional','2026-05-05',8),(28,'Trap','2026-05-05',8),(29,'Favoritas','2026-05-05',9),(30,'Reggaeton Vieja Escuela','2026-05-05',10),(31,'Pop Romántico','2026-05-05',10),(32,'Estudiando','2026-05-05',10),(58,'mi canciones','2026-05-17',13),(59,'mi podcasts','2026-05-17',13);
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

--
-- Table structure for table `playlist_cancion`
--

DROP TABLE IF EXISTS `playlist_cancion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `playlist_cancion` (
  `id_playlist` int NOT NULL,
  `id_cancion` int NOT NULL,
  PRIMARY KEY (`id_playlist`,`id_cancion`),
  KEY `id_cancion` (`id_cancion`),
  CONSTRAINT `playlist_cancion_ibfk_1` FOREIGN KEY (`id_playlist`) REFERENCES `playlist` (`id_playlist`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `playlist_cancion_ibfk_2` FOREIGN KEY (`id_cancion`) REFERENCES `audio` (`id_audio`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `playlist_cancion`
--

LOCK TABLES `playlist_cancion` WRITE;
/*!40000 ALTER TABLE `playlist_cancion` DISABLE KEYS */;
INSERT INTO `playlist_cancion` VALUES (1,24),(9,24),(25,24),(31,24),(1,25),(9,25),(31,25),(59,44),(59,50),(21,60),(22,60),(22,61),(22,64),(21,66),(58,67);
/*!40000 ALTER TABLE `playlist_cancion` ENABLE KEYS */;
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
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_free_max_3_canciones_por_playlist` BEFORE INSERT ON `playlist_cancion` FOR EACH ROW BEGIN
    DECLARE tipo_usuario VARCHAR(20);
    DECLARE total_canciones INT;
    SELECT u.tipo INTO tipo_usuario FROM playlist p JOIN usuario u ON p.id_usuario = u.id_usuario WHERE p.id_playlist = NEW.id_playlist;
    SELECT COUNT(*) INTO total_canciones FROM playlist_cancion WHERE id_playlist = NEW.id_playlist;
    IF tipo_usuario = 'FREE' AND total_canciones >= 3 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Un usuario FREE no puede tener mas de 3 canciones por playlist';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `podcast`
--

DROP TABLE IF EXISTS `podcast`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `podcast` (
  `id_audio` int NOT NULL,
  `id_podcaster` int NOT NULL,
  `colaboradores` text,
  PRIMARY KEY (`id_audio`),
  KEY `id_podcaster` (`id_podcaster`),
  CONSTRAINT `podcast_ibfk_1` FOREIGN KEY (`id_audio`) REFERENCES `audio` (`id_audio`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `podcast_ibfk_2` FOREIGN KEY (`id_podcaster`) REFERENCES `artista` (`id_artista`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `podcast`
--

LOCK TABLES `podcast` WRITE;
/*!40000 ALTER TABLE `podcast` DISABLE KEYS */;
INSERT INTO `podcast` VALUES (42,16,'Invitado: Sam Altman'),(43,16,'Invitado: Hacker Ético'),(44,16,'Invitado: Cripto experto'),(45,16,'Invitado: Mark Zuckerberg'),(46,17,'Invitado: Cómico'),(47,17,'Invitado: Humorista'),(48,17,'Invitado: Papá Noel'),(49,18,'Colaborador: Historiador'),(50,18,'Colaborador: Arqueólogo'),(51,18,'Colaborador: Filósofo'),(52,18,'Colaborador: Antropólogo'),(53,19,'Invitado: Denis Villeneuve'),(54,19,'Invitado: Christopher Nolan'),(55,19,'Invitado: Greta Gerwig'),(56,19,'Invitado: Crítico de cine'),(57,20,'Invitado: Comentarista'),(58,20,'Invitado: Jugador NBA'),(59,20,'Invitado: Tenista profesional');
/*!40000 ALTER TABLE `podcast` ENABLE KEYS */;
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
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_podcast_solo_podcaster_ins` BEFORE INSERT ON `podcast` FOR EACH ROW BEGIN
    DECLARE tipo_art VARCHAR(20);
    SELECT tipo INTO tipo_art FROM artista WHERE id_artista = NEW.id_podcaster;
    IF tipo_art <> 'PODCASTER' THEN SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'El autor de un podcast debe ser un PODCASTER'; END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_podcast_solo_podcaster_upd` BEFORE UPDATE ON `podcast` FOR EACH ROW BEGIN
    DECLARE tipo_art VARCHAR(20);
    SELECT tipo INTO tipo_art FROM artista WHERE id_artista = NEW.id_podcaster;
    IF tipo_art <> 'PODCASTER' THEN SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'El autor de un podcast debe ser un PODCASTER'; END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `reproduccion`
--

DROP TABLE IF EXISTS `reproduccion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reproduccion` (
  `id_reproduccion` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `id_audio` int NOT NULL,
  `fecha` datetime NOT NULL,
  PRIMARY KEY (`id_reproduccion`),
  KEY `id_usuario` (`id_usuario`),
  KEY `id_audio` (`id_audio`),
  KEY `idx_reproduccion_fecha` (`fecha`),
  CONSTRAINT `reproduccion_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `reproduccion_ibfk_2` FOREIGN KEY (`id_audio`) REFERENCES `audio` (`id_audio`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=135 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reproduccion`
--

LOCK TABLES `reproduccion` WRITE;
/*!40000 ALTER TABLE `reproduccion` DISABLE KEYS */;
INSERT INTO `reproduccion` VALUES (1,1,1,'2026-04-05 15:46:37'),(2,1,2,'2026-04-06 15:46:37'),(3,1,3,'2026-04-07 15:46:37'),(4,1,42,'2026-04-26 15:46:37'),(5,1,43,'2026-04-27 15:46:37'),(6,1,46,'2026-04-28 15:46:37'),(7,1,49,'2026-04-29 15:46:37'),(8,1,53,'2026-04-30 15:46:37'),(9,2,18,'2026-04-15 15:46:37'),(10,2,19,'2026-04-16 15:46:37'),(11,2,20,'2026-04-17 15:46:37'),(12,2,48,'2026-04-28 15:46:37'),(13,2,52,'2026-04-29 15:46:37'),(14,3,1,'2026-04-10 15:46:37'),(15,3,2,'2026-04-11 15:46:37'),(16,3,13,'2026-04-13 15:46:37'),(17,3,44,'2026-04-26 15:46:37'),(18,3,54,'2026-04-27 15:46:37'),(19,4,28,'2026-04-20 15:46:37'),(20,4,29,'2026-04-21 15:46:37'),(21,4,30,'2026-04-22 15:46:37'),(22,5,32,'2026-04-05 15:46:37'),(23,5,33,'2026-04-06 15:46:37'),(24,5,45,'2026-04-18 15:46:37'),(25,5,49,'2026-04-19 15:46:37'),(26,5,53,'2026-04-20 15:46:37'),(27,5,57,'2026-04-21 15:46:37'),(28,5,58,'2026-04-22 15:46:37'),(29,6,1,'2026-04-23 15:46:37'),(30,6,2,'2026-04-24 15:46:37'),(31,6,3,'2026-04-25 15:46:37'),(32,7,4,'2026-04-25 15:46:37'),(33,7,5,'2026-04-26 15:46:37'),(34,7,24,'2026-04-27 15:46:37'),(35,8,32,'2026-04-27 15:46:37'),(36,8,33,'2026-04-28 15:46:37'),(37,8,40,'2026-04-29 15:46:37'),(38,9,18,'2026-04-29 15:46:37'),(39,9,19,'2026-04-30 15:46:37'),(40,9,20,'2026-05-01 15:46:37'),(41,10,1,'2026-04-20 15:46:37'),(42,10,9,'2026-04-21 15:46:37'),(43,10,16,'2026-04-22 15:46:37'),(44,13,24,'2026-05-10 12:33:24'),(45,13,60,'2026-05-10 12:33:46'),(46,13,63,'2026-05-10 12:34:01'),(47,6,64,'2026-05-10 16:12:55'),(48,6,25,'2026-05-10 16:22:03'),(49,6,24,'2026-05-10 16:36:48'),(50,6,25,'2026-05-10 16:47:56'),(51,6,25,'2026-05-10 16:48:44'),(52,6,24,'2026-05-10 17:14:25'),(53,6,71,'2026-05-10 17:20:11'),(54,6,71,'2026-05-10 17:20:53'),(55,6,70,'2026-05-10 17:21:28'),(56,6,56,'2026-05-10 17:55:10'),(57,6,47,'2026-05-10 17:56:06'),(58,6,57,'2026-05-10 18:01:23'),(59,6,59,'2026-05-10 18:13:04'),(60,6,47,'2026-05-10 18:23:30'),(61,6,47,'2026-05-10 18:24:11'),(62,6,49,'2026-05-10 19:25:59'),(63,6,57,'2026-05-10 19:34:03'),(64,6,59,'2026-05-10 19:34:35'),(65,6,44,'2026-05-10 19:35:00'),(66,6,53,'2026-05-10 19:35:27'),(67,6,49,'2026-05-10 19:36:32'),(68,6,50,'2026-05-10 19:37:01'),(69,6,66,'2026-05-10 20:10:42'),(70,6,66,'2026-05-10 20:11:23'),(71,6,68,'2026-05-10 20:11:50'),(72,6,62,'2026-05-10 20:12:41'),(73,6,61,'2026-05-10 20:22:40'),(74,6,60,'2026-05-10 20:22:59'),(75,6,64,'2026-05-10 20:23:43'),(76,6,64,'2026-05-10 20:24:06'),(77,13,62,'2026-05-12 21:01:30'),(78,13,24,'2026-05-12 21:02:14'),(79,13,25,'2026-05-12 21:02:40'),(80,13,25,'2026-05-12 21:03:44'),(81,13,60,'2026-05-12 21:17:22'),(82,13,62,'2026-05-12 21:20:08'),(83,13,62,'2026-05-12 21:20:18'),(84,13,60,'2026-05-12 22:03:53'),(85,13,53,'2026-05-12 22:52:03'),(86,13,54,'2026-05-12 22:52:21'),(87,13,64,'2026-05-12 22:55:13'),(88,13,43,'2026-05-12 22:56:21'),(89,13,43,'2026-05-12 23:31:01'),(90,13,43,'2026-05-12 23:31:18'),(91,13,52,'2026-05-12 23:32:26'),(92,13,63,'2026-05-12 23:51:11'),(93,13,62,'2026-05-12 23:51:31'),(94,13,47,'2026-05-12 23:53:47'),(95,13,64,'2026-05-12 23:54:46'),(96,13,66,'2026-05-12 23:55:13'),(97,13,65,'2026-05-12 23:56:14'),(98,13,64,'2026-05-12 23:56:18'),(99,13,64,'2026-05-12 23:56:27'),(100,13,65,'2026-05-12 23:56:33'),(101,13,64,'2026-05-12 23:56:43'),(102,13,62,'2026-05-13 00:01:35'),(103,13,60,'2026-05-13 00:24:38'),(104,13,60,'2026-05-13 00:25:06'),(105,13,62,'2026-05-13 00:25:39'),(106,13,45,'2026-05-13 00:26:26'),(107,1,60,'2026-05-13 00:28:04'),(108,1,61,'2026-05-13 00:28:20'),(109,1,61,'2026-05-13 00:28:37'),(110,6,65,'2026-05-13 00:29:44'),(111,6,45,'2026-05-13 00:34:12'),(112,6,60,'2026-05-13 00:34:54'),(113,13,24,'2026-05-16 15:40:17'),(114,13,25,'2026-05-17 09:02:45'),(115,13,59,'2026-05-17 09:03:05'),(116,13,65,'2026-05-17 09:03:38'),(117,13,24,'2026-05-17 11:02:59'),(118,13,66,'2026-05-17 11:13:38'),(119,13,60,'2026-05-17 11:14:14'),(120,13,65,'2026-05-17 11:14:27'),(121,13,66,'2026-05-17 11:14:39'),(122,13,24,'2026-05-17 13:23:57'),(123,13,60,'2026-05-17 14:02:41'),(124,13,64,'2026-05-17 14:03:34'),(125,13,64,'2026-05-17 14:04:19'),(126,13,65,'2026-05-17 14:04:24'),(127,13,66,'2026-05-17 14:04:34'),(128,13,67,'2026-05-17 14:04:58'),(129,13,66,'2026-05-17 14:06:09'),(130,13,60,'2026-05-17 14:07:41'),(131,13,60,'2026-05-17 14:08:10'),(132,13,47,'2026-05-17 14:09:38'),(133,13,48,'2026-05-17 14:12:25'),(134,13,59,'2026-05-17 15:11:02');
/*!40000 ALTER TABLE `reproduccion` ENABLE KEYS */;
UNLOCK TABLES;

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
INSERT INTO `usuario` VALUES (1,'Oier','Iturralde','Euskera','oier_premium','123','2000-01-01','2026-05-05','PREMIUM','2027-05-05'),(2,'Ane','Garcia','Castellano','ane_premium','124','1995-05-10','2026-05-05','PREMIUM','2026-11-05'),(3,'Mikel','Lopez','Castellano','mikel_premium','125','1998-03-15','2026-05-05','PREMIUM','2028-05-05'),(4,'Nerea','Sanchez','Euskera','nerea_premium','126','1997-07-22','2026-05-05','PREMIUM','2026-08-05'),(5,'Iker','Fernandez','Castellano','iker_premium','127','1999-12-01','2026-05-05','PREMIUM','2027-05-05'),(6,'Jon','Gomez','Castellano','jon_free','128','2002-07-20','2026-05-05','FREE',NULL),(7,'Maider','Aguirre','Euskera','maider_free','129','2003-11-30','2026-05-05','FREE',NULL),(8,'Ander','Martinez','Castellano','ander_free','1234','2001-09-25','2026-05-05','FREE',NULL),(9,'Leire','Fernandez','Euskera','leire_free','1210','2004-01-05','2026-05-05','FREE',NULL),(10,'Unai','Rodriguez','Castellano','unai_free','1211','2002-04-18','2026-05-05','FREE',NULL),(11,'Admin','Sistema','Castellano','admin','admin123','1990-01-01','2026-05-05','ADMIN',NULL),(12,'Super','Admin','Castellano','superadmin','admin124','1985-06-15','2026-05-05','ADMIN',NULL),(13,'Koldo','Lopez','Español','koldo','123','2000-05-10','2026-05-06','PREMIUM','2027-05-08');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `vista_favoritos_usuario`
--

DROP TABLE IF EXISTS `vista_favoritos_usuario`;
/*!50001 DROP VIEW IF EXISTS `vista_favoritos_usuario`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vista_favoritos_usuario` AS SELECT 
 1 AS `username`,
 1 AS `cancion`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vista_playlists_usuario`
--

DROP TABLE IF EXISTS `vista_playlists_usuario`;
/*!50001 DROP VIEW IF EXISTS `vista_playlists_usuario`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vista_playlists_usuario` AS SELECT 
 1 AS `username`,
 1 AS `playlist`,
 1 AS `fecha_creacion`,
 1 AS `total_canciones`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vista_top_artistas`
--

DROP TABLE IF EXISTS `vista_top_artistas`;
/*!50001 DROP VIEW IF EXISTS `vista_top_artistas`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vista_top_artistas` AS SELECT 
 1 AS `id_artista`,
 1 AS `nombre`,
 1 AS `tipo`,
 1 AS `reproducciones`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vista_top_canciones`
--

DROP TABLE IF EXISTS `vista_top_canciones`;
/*!50001 DROP VIEW IF EXISTS `vista_top_canciones`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vista_top_canciones` AS SELECT 
 1 AS `id_audio`,
 1 AS `titulo`,
 1 AS `reproducciones`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vista_top_playlists`
--

DROP TABLE IF EXISTS `vista_top_playlists`;
/*!50001 DROP VIEW IF EXISTS `vista_top_playlists`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vista_top_playlists` AS SELECT 
 1 AS `id_playlist`,
 1 AS `playlist`,
 1 AS `propietario`,
 1 AS `total_canciones`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vista_top_podcasts`
--

DROP TABLE IF EXISTS `vista_top_podcasts`;
/*!50001 DROP VIEW IF EXISTS `vista_top_podcasts`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vista_top_podcasts` AS SELECT 
 1 AS `id_audio`,
 1 AS `titulo`,
 1 AS `reproducciones`*/;
SET character_set_client = @saved_cs_client;

--
-- Dumping events for database 'spotify_reto3'
--

--
-- Dumping routines for database 'spotify_reto3'
--
/*!50003 DROP PROCEDURE IF EXISTS `activar_premium` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `activar_premium`(IN p_id_usuario INT, IN p_fecha_renovacion DATE)
BEGIN UPDATE usuario SET tipo='PREMIUM', fecha_renovacion_premium=p_fecha_renovacion WHERE id_usuario=p_id_usuario; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `agregar_cancion_playlist` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `agregar_cancion_playlist`(IN p_id_playlist INT, IN p_id_cancion INT)
BEGIN INSERT INTO playlist_cancion(id_playlist,id_cancion) VALUES(p_id_playlist,p_id_cancion); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `borrar_album` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `borrar_album`(IN p_id_album INT)
BEGIN DELETE FROM album WHERE id_album=p_id_album; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `borrar_artista` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `borrar_artista`(IN p_id_artista INT)
BEGIN DELETE FROM artista WHERE id_artista=p_id_artista; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `borrar_cancion` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `borrar_cancion`(IN p_id_audio INT)
BEGIN DELETE FROM audio WHERE id_audio=p_id_audio; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `borrar_playlist` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `borrar_playlist`(IN p_id_playlist INT)
BEGIN DELETE FROM playlist WHERE id_playlist=p_id_playlist; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `borrar_podcast` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `borrar_podcast`(IN p_id_audio INT)
BEGIN DELETE FROM audio WHERE id_audio=p_id_audio; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `crear_playlist` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `crear_playlist`(IN p_titulo VARCHAR(100), IN p_id_usuario INT)
BEGIN INSERT INTO playlist(titulo,fecha_creacion,id_usuario) VALUES(p_titulo,CURDATE(),p_id_usuario); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `insertar_album` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `insertar_album`(IN p_titulo VARCHAR(100), IN p_genero VARCHAR(50), IN p_descripcion TEXT, IN p_anio INT, IN p_imagen VARCHAR(255), IN p_id_artista INT)
BEGIN INSERT INTO album(titulo,genero,descripcion,anio_publicacion,imagen_portada,id_artista) VALUES(p_titulo,p_genero,p_descripcion,p_anio,p_imagen,p_id_artista); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `insertar_artista` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `insertar_artista`(IN p_nombre VARCHAR(100), IN p_imagen VARCHAR(255), IN p_genero VARCHAR(50), IN p_descripcion TEXT, IN p_tipo ENUM('MUSICO','PODCASTER'), IN p_tipo_musico ENUM('SOLISTA','GRUPO'))
BEGIN INSERT INTO artista(nombre, imagen, genero, descripcion, tipo, tipo_musico) VALUES(p_nombre,p_imagen,p_genero,p_descripcion,p_tipo,p_tipo_musico); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `insertar_cancion` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `insertar_cancion`(IN p_titulo VARCHAR(100), IN p_duracion INT, IN p_imagen VARCHAR(255), IN p_id_album INT)
BEGIN INSERT INTO audio(titulo,duracion,imagen,tipo) VALUES(p_titulo,p_duracion,p_imagen,'CANCION'); INSERT INTO cancion(id_audio,id_album) VALUES(LAST_INSERT_ID(),p_id_album); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `insertar_podcast` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `insertar_podcast`(IN p_titulo VARCHAR(100), IN p_duracion INT, IN p_imagen VARCHAR(255), IN p_id_podcaster INT, IN p_colaboradores TEXT)
BEGIN INSERT INTO audio(titulo,duracion,imagen,tipo) VALUES(p_titulo,p_duracion,p_imagen,'PODCAST'); INSERT INTO podcast(id_audio,id_podcaster,colaboradores) VALUES(LAST_INSERT_ID(),p_id_podcaster,p_colaboradores); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `marcar_favorito` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `marcar_favorito`(IN p_id_usuario INT, IN p_id_cancion INT)
BEGIN INSERT IGNORE INTO favoritos(id_usuario,id_cancion) VALUES(p_id_usuario,p_id_cancion); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `modificar_album` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `modificar_album`(IN p_id_album INT, IN p_titulo VARCHAR(100), IN p_genero VARCHAR(50), IN p_descripcion TEXT, IN p_anio INT, IN p_imagen VARCHAR(255))
BEGIN UPDATE album SET titulo=p_titulo, genero=p_genero, descripcion=p_descripcion, anio_publicacion=p_anio, imagen_portada=p_imagen WHERE id_album=p_id_album; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `modificar_artista` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `modificar_artista`(IN p_id_artista INT, IN p_nombre VARCHAR(100), IN p_imagen VARCHAR(255), IN p_genero VARCHAR(50), IN p_descripcion TEXT, IN p_tipo_musico ENUM('SOLISTA','GRUPO'))
BEGIN UPDATE artista SET nombre=p_nombre, imagen=p_imagen, genero=p_genero, descripcion=p_descripcion, tipo_musico=p_tipo_musico WHERE id_artista=p_id_artista; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `modificar_cancion` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `modificar_cancion`(IN p_id_audio INT, IN p_titulo VARCHAR(100), IN p_duracion INT, IN p_imagen VARCHAR(255), IN p_id_album INT)
BEGIN UPDATE audio SET titulo=p_titulo,duracion=p_duracion,imagen=p_imagen WHERE id_audio=p_id_audio; UPDATE cancion SET id_album=p_id_album WHERE id_audio=p_id_audio; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `modificar_podcast` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `modificar_podcast`(IN p_id_audio INT, IN p_titulo VARCHAR(100), IN p_duracion INT, IN p_imagen VARCHAR(255), IN p_id_podcaster INT, IN p_colaboradores TEXT)
BEGIN UPDATE audio SET titulo=p_titulo,duracion=p_duracion,imagen=p_imagen WHERE id_audio=p_id_audio; UPDATE podcast SET id_podcaster=p_id_podcaster,colaboradores=p_colaboradores WHERE id_audio=p_id_audio; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `modificar_usuario` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `modificar_usuario`(IN p_id_usuario INT, IN p_nombre VARCHAR(50), IN p_apellido VARCHAR(50), IN p_idioma VARCHAR(30), IN p_password VARCHAR(100))
BEGIN UPDATE usuario SET nombre=p_nombre, apellido=p_apellido, idioma=p_idioma, password=p_password WHERE id_usuario=p_id_usuario; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `quitar_cancion_playlist` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `quitar_cancion_playlist`(IN p_id_playlist INT, IN p_id_cancion INT)
BEGIN DELETE FROM playlist_cancion WHERE id_playlist=p_id_playlist AND id_cancion=p_id_cancion; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `quitar_favorito` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `quitar_favorito`(IN p_id_usuario INT, IN p_id_cancion INT)
BEGIN DELETE FROM favoritos WHERE id_usuario=p_id_usuario AND id_cancion=p_id_cancion; END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `registrar_cliente` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `registrar_cliente`(IN p_nombre VARCHAR(50), IN p_apellido VARCHAR(50), IN p_idioma VARCHAR(30), IN p_username VARCHAR(50), IN p_password VARCHAR(100), IN p_fecha_nacimiento DATE, IN p_tipo ENUM('FREE','PREMIUM'), IN p_fecha_renovacion DATE)
BEGIN
    INSERT INTO usuario(nombre, apellido, idioma, username, password, fecha_nacimiento, fecha_registro, tipo, fecha_renovacion_premium)
    VALUES(p_nombre, p_apellido, p_idioma, p_username, p_password, p_fecha_nacimiento, CURDATE(), p_tipo, p_fecha_renovacion);
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `registrar_reproduccion` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `registrar_reproduccion`(IN p_id_usuario INT, IN p_id_audio INT)
BEGIN INSERT INTO reproduccion(id_usuario,id_audio,fecha) VALUES(p_id_usuario,p_id_audio,NOW()); END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Final view structure for view `vista_favoritos_usuario`
--

/*!50001 DROP VIEW IF EXISTS `vista_favoritos_usuario`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vista_favoritos_usuario` AS select `u`.`username` AS `username`,`au`.`titulo` AS `cancion` from ((`favoritos` `f` join `usuario` `u` on((`f`.`id_usuario` = `u`.`id_usuario`))) join `audio` `au` on((`f`.`id_cancion` = `au`.`id_audio`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vista_playlists_usuario`
--

/*!50001 DROP VIEW IF EXISTS `vista_playlists_usuario`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vista_playlists_usuario` AS select `u`.`username` AS `username`,`p`.`titulo` AS `playlist`,`p`.`fecha_creacion` AS `fecha_creacion`,count(`pc`.`id_cancion`) AS `total_canciones` from ((`usuario` `u` join `playlist` `p` on((`u`.`id_usuario` = `p`.`id_usuario`))) left join `playlist_cancion` `pc` on((`p`.`id_playlist` = `pc`.`id_playlist`))) group by `u`.`username`,`p`.`titulo`,`p`.`fecha_creacion` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vista_top_artistas`
--

/*!50001 DROP VIEW IF EXISTS `vista_top_artistas`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vista_top_artistas` AS select `ar`.`id_artista` AS `id_artista`,`ar`.`nombre` AS `nombre`,`ar`.`tipo` AS `tipo`,count(`r`.`id_reproduccion`) AS `reproducciones` from (((`artista` `ar` left join `album` `al` on((`ar`.`id_artista` = `al`.`id_artista`))) left join `cancion` `c` on((`al`.`id_album` = `c`.`id_album`))) left join `reproduccion` `r` on((`c`.`id_audio` = `r`.`id_audio`))) group by `ar`.`id_artista`,`ar`.`nombre`,`ar`.`tipo` order by `reproducciones` desc */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vista_top_canciones`
--

/*!50001 DROP VIEW IF EXISTS `vista_top_canciones`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vista_top_canciones` AS select `au`.`id_audio` AS `id_audio`,`au`.`titulo` AS `titulo`,count(`r`.`id_reproduccion`) AS `reproducciones` from (`audio` `au` left join `reproduccion` `r` on((`au`.`id_audio` = `r`.`id_audio`))) where (`au`.`tipo` = 'CANCION') group by `au`.`id_audio`,`au`.`titulo` order by `reproducciones` desc */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vista_top_playlists`
--

/*!50001 DROP VIEW IF EXISTS `vista_top_playlists`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vista_top_playlists` AS select `p`.`id_playlist` AS `id_playlist`,`p`.`titulo` AS `playlist`,`u`.`username` AS `propietario`,count(`pc`.`id_cancion`) AS `total_canciones` from ((`playlist` `p` join `usuario` `u` on((`p`.`id_usuario` = `u`.`id_usuario`))) left join `playlist_cancion` `pc` on((`p`.`id_playlist` = `pc`.`id_playlist`))) group by `p`.`id_playlist`,`p`.`titulo`,`u`.`username` order by `total_canciones` desc */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vista_top_podcasts`
--

/*!50001 DROP VIEW IF EXISTS `vista_top_podcasts`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vista_top_podcasts` AS select `au`.`id_audio` AS `id_audio`,`au`.`titulo` AS `titulo`,count(`r`.`id_reproduccion`) AS `reproducciones` from (`audio` `au` left join `reproduccion` `r` on((`au`.`id_audio` = `r`.`id_audio`))) where (`au`.`tipo` = 'PODCAST') group by `au`.`id_audio`,`au`.`titulo` order by `reproducciones` desc */;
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

-- Dump completed on 2026-05-17 18:03:58
