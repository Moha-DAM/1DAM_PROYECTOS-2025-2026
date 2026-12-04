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
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `album`
--

LOCK TABLES `album` WRITE;
/*!40000 ALTER TABLE `album` DISABLE KEYS */;
INSERT INTO `album` VALUES (8,'Alpha','Pop','Álbum',2019,'aitana_alpha.jpg',4),(18,'Jaio.Musika.Hil','Rock','Album de Berri Txarrak',2005,'berri_jaio.jpg',11),(19,'Hit Me Hard and Soft','Pop','Album de Billie Eilish',2024,'billie_hitme.jpg',7),(20,'BZRP Music Sessions','Urbano','Album de Bizarrap',2023,'bizarrap_sessions.jpg',22),(22,'Future Nostalgia','Pop','Album de Dua Lipa',2020,'dualipa_future.jpg',6),(23,'Desde el Fin del Mundo','Trap','Album de Duki',2021,'duki_finmundo.jpg',23),(25,'El Madrileño','Alternativo','Album de C. Tangana',2021,'tangana_madrileno.jpg',5),(41,'Album_prueba','Prueba','Cancion Prueba',2026,'imgCancion.jpg',37);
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
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `artista`
--

LOCK TABLES `artista` WRITE;
/*!40000 ALTER TABLE `artista` DISABLE KEYS */;
INSERT INTO `artista` VALUES (4,'Aitana','aitana.jpg','Pop',2018,'Cantante española','MUSICO','SOLISTA'),(5,'C. Tangana','tangana.jpg','Urbano',2016,'Rapero español','MUSICO','SOLISTA'),(6,'Dua Lipa','dualipa.jpg','Pop',2015,'Cantante británica','MUSICO','SOLISTA'),(7,'Billie Eilish','billie.jpg','Alternative',2016,'Cantante estadounidense','MUSICO','SOLISTA'),(11,'Berri Txarrak','berri.jpg','Rock',1994,'Grupo vasco','MUSICO','GRUPO'),(16,'Tech Podcast','tech.jpg','Tecnología',2020,'Podcast tech','PODCASTER',NULL),(17,'Comedia Sin Filtro','comedia.jpg','Comedia',2019,'Podcast humor','PODCASTER',NULL),(18,'Historia Viva','historia.jpg','Historia',2018,'Podcast historia','PODCASTER',NULL),(19,'Cinephiles','cine.jpg','Cine',2021,'Podcast cine','PODCASTER',NULL),(20,'Deportes Extremos','deportes.jpg','Deportes',2020,'Podcast deportes','PODCASTER',NULL),(22,'Bizarrap','bizarrap.jpg','Electrónica',2017,'Invitado','MUSICO','SOLISTA'),(23,'Duki','dukirapper.jpg','Trap',2016,'Invitado','MUSICO','SOLISTA'),(37,'Prueba_Musico','imgCancion.jpg','Jaz',2010,'Jaz Africa','MUSICO','GRUPO'),(38,'Prueba_Podcaster','imgPodcast.jpg','Comida',2002,'Comida Africana','PODCASTER',NULL);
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
) ENGINE=InnoDB AUTO_INCREMENT=80 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audio`
--

LOCK TABLES `audio` WRITE;
/*!40000 ALTER TABLE `audio` DISABLE KEYS */;
INSERT INTO `audio` VALUES (24,'Teléfono',180,'telefono.jpg','CANCION','ambientaudiovision-coverless-book-lofi-186307.mp3'),(25,'Vas a Quedarte',210,'vas.jpg','CANCION','clavier-music-calm-ambient-piano-264620.mp3'),(42,'Tech - ChatGPT y futuro IA',1800,'chatgpt.jpg','PODCAST','gente.mp3'),(44,'Tech - Blockchain y NFTs',2000,'blockchain.jpg','PODCAST','noticia.mp3'),(46,'Comedia - Episodio 10',1500,'comedia10.jpg','PODCAST','comedia.mp3'),(47,'Comedia - Episodio 11',1800,'comedia11.jpg','PODCAST','koko.mp3'),(49,'Historia - Roma Imperial',2400,'roma.jpg','PODCAST','historia.mp3'),(50,'Historia - Antiguo Egipto',2100,'egipto.jpg','PODCAST','animales.mp3'),(53,'Cine - Dune 2',2700,'dune.jpg','PODCAST','imaginacion.mp3'),(55,'Cine - Barbie',2500,'barbie.jpg','PODCAST','comedia.mp3'),(58,'Deportes - Baloncesto NBA',1900,'nba.jpg','PODCAST','trabajo.mp3'),(59,'Deportes - Tenis: Wimbledon',1700,'wimbledon.jpg','PODCAST','sport.mp3'),(60,'Oreka',210,'berri_oreka.jpg','CANCION','ruiz-frank-ocean-type-beat-346699.mp3'),(61,'Jaio Musika Hil',230,'berri_jaio_song.jpg','CANCION','audiodollar-djent-326472.mp3'),(62,'Lunch',180,'billie_lunch.jpg','CANCION','alanajordan-walk-of-shame-361472.mp3'),(63,'Birds of a Feather',210,'billie_birds.jpg','CANCION','lttmedia-little-dolphin-fin-274776.mp3'),(64,'Session 52',200,'bizarrap_52.jpg','CANCION','dmsoundworks-bounce_bad-bunny-x-j-balvin-x-anuel-aa-typebeat-405525.mp3'),(65,'Session 53',215,'bizarrap_53.jpg','CANCION','u_tb5l28tvgs-raghav-raj-lyrical-english-447685.mp3'),(66,'Levitating',203,'dualipa_levitating.jpg','CANCION','JdM-Official-In-My-Bed.mp3'),(67,'Physical',193,'dualipa_physical.jpg','CANCION','suryanata-noctilucent-circuit-406493.mp3'),(68,'Malbec',190,'duki_malbec.jpg','CANCION','JdM-Official-In-My-Bed.mp3'),(69,'Cascada',205,'duki_cascada.jpg','CANCION','musiclaundry-khwaab-ka-musafir-romantic-hindi-song-ai-music-original-lyrics-477286.mp3'),(70,'Tú Me Dejaste De Querer',198,'tangana_tu.jpg','CANCION','chinmayawasthi-hold-me-tight-278286.mp3'),(71,'Demasiadas Mujeres',175,'tangana_mujeres.jpg','CANCION','hasenchat-i-blame-you-2025-hiphop-remake-1-436895.mp3'),(78,'Prueba_CancionClienteFree',30,'imgCancion.jpg','CANCION','Cancion_PruebaClienteFree.mp3'),(79,'Podcast_PruebaClienteFree',14,'imgPodcast.jpg','PODCAST','Podcast_PruebaClienteFree.mp3');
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
INSERT INTO `cancion` VALUES (24,8),(25,8),(60,18),(61,18),(62,19),(63,19),(64,20),(65,20),(66,22),(67,22),(68,23),(69,23),(70,25),(71,25),(78,41);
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
INSERT INTO `cancion_artista_invitado` VALUES (60,4),(66,4),(68,4),(78,4),(61,5),(62,5),(69,5),(64,6),(70,6),(65,7),(71,7),(24,22),(67,22),(25,23),(63,23);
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
INSERT INTO `favoritos` VALUES (1,24),(2,24),(4,24),(5,24),(7,24),(10,24),(2,25),(4,25),(13,25),(15,25),(14,47),(15,47),(14,58),(6,60),(13,60),(14,63),(14,65),(15,78);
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
) ENGINE=InnoDB AUTO_INCREMENT=67 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `playlist`
--

LOCK TABLES `playlist` WRITE;
/*!40000 ALTER TABLE `playlist` DISABLE KEYS */;
INSERT INTO `playlist` VALUES (1,'Top Favoritas','2026-05-05',1),(2,'Rock Vasco','2026-05-05',1),(3,'Urbano Mix','2026-05-05',1),(4,'Para Entrenar','2026-05-05',1),(5,'Chill Out','2026-05-05',1),(6,'Canciones Favoritas','2026-05-05',1),(7,'Lo Nuevo 2024','2026-05-05',1),(8,'Clásicos','2026-05-05',1),(9,'Mujeres en la Música','2026-05-05',2),(10,'Flamenco Pop','2026-05-05',2),(11,'Canciones para llorar','2026-05-05',2),(12,'Happy Morning','2026-05-05',2),(13,'Road Trip','2026-05-05',2),(14,'Trap Latino','2026-05-05',3),(15,'Rock Clásico','2026-05-05',3),(16,'Canciones Mikel','2026-05-05',3),(17,'Euskal Herria','2026-05-05',4),(18,'Pop Español','2026-05-05',4),(19,'International Hits','2026-05-05',5),(20,'Alternative Indie','2026-05-05',5),(21,'Mis Preferidas','2026-05-05',6),(22,'Rock Nacional','2026-05-05',6),(24,'Euskal Rock','2026-05-05',7),(25,'Pop Español','2026-05-05',7),(26,'Latino Hits','2026-05-05',7),(27,'Rock Internacional','2026-05-05',8),(28,'Trap','2026-05-05',8),(29,'Favoritas','2026-05-05',9),(30,'Reggaeton Vieja Escuela','2026-05-05',10),(31,'Pop Romántico','2026-05-05',10),(32,'Estudiando','2026-05-05',10),(58,'mi canciones','2026-05-17',13),(59,'mi podcasts','2026-05-17',13),(63,'mi canciones','2026-05-18',15),(64,'mi podcast1','2026-05-18',15),(65,'mi podcasts2','2026-05-18',15),(66,'mi caciones +','2026-05-18',15);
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
INSERT INTO `playlist_cancion` VALUES (1,24),(9,24),(25,24),(31,24),(1,25),(9,25),(31,25),(64,47),(66,47),(21,60),(22,60),(58,60),(59,60),(22,61),(22,64),(21,66),(58,67),(66,78);
/*!40000 ALTER TABLE `playlist_cancion` ENABLE KEYS */;
UNLOCK TABLES;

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
INSERT INTO `podcast` VALUES (42,16,'Invitado: Sam Altman'),(44,16,'Invitado: Cripto experto'),(46,17,'Invitado: Cómico'),(47,17,'Invitado: Humorista'),(49,18,'Colaborador: Historiador'),(50,18,'Colaborador: Arqueólogo'),(53,19,'Invitado: Denis Villeneuve'),(55,19,'Invitado: Greta Gerwig'),(58,20,'Invitado: Jugador NBA'),(59,20,'Invitado: Tenista profesional'),(79,38,'koldo');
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
) ENGINE=InnoDB AUTO_INCREMENT=959 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reproduccion`
--

LOCK TABLES `reproduccion` WRITE;
/*!40000 ALTER TABLE `reproduccion` DISABLE KEYS */;
INSERT INTO `reproduccion` VALUES (4,1,42,'2026-04-26 15:46:37'),(6,1,46,'2026-04-28 15:46:37'),(7,1,49,'2026-04-29 15:46:37'),(8,1,53,'2026-04-30 15:46:37'),(17,3,44,'2026-04-26 15:46:37'),(25,5,49,'2026-04-19 15:46:37'),(26,5,53,'2026-04-20 15:46:37'),(28,5,58,'2026-04-22 15:46:37'),(34,7,24,'2026-04-27 15:46:37'),(44,13,24,'2026-05-10 12:33:24'),(45,13,60,'2026-05-10 12:33:46'),(46,13,63,'2026-05-10 12:34:01'),(47,6,64,'2026-05-10 16:12:55'),(48,6,25,'2026-05-10 16:22:03'),(49,6,24,'2026-05-10 16:36:48'),(50,6,25,'2026-05-10 16:47:56'),(51,6,25,'2026-05-10 16:48:44'),(52,6,24,'2026-05-10 17:14:25'),(53,6,71,'2026-05-10 17:20:11'),(54,6,71,'2026-05-10 17:20:53'),(55,6,70,'2026-05-10 17:21:28'),(57,6,47,'2026-05-10 17:56:06'),(59,6,59,'2026-05-10 18:13:04'),(60,6,47,'2026-05-10 18:23:30'),(61,6,47,'2026-05-10 18:24:11'),(62,6,49,'2026-05-10 19:25:59'),(64,6,59,'2026-05-10 19:34:35'),(65,6,44,'2026-05-10 19:35:00'),(66,6,53,'2026-05-10 19:35:27'),(67,6,49,'2026-05-10 19:36:32'),(68,6,50,'2026-05-10 19:37:01'),(69,6,66,'2026-05-10 20:10:42'),(70,6,66,'2026-05-10 20:11:23'),(71,6,68,'2026-05-10 20:11:50'),(72,6,62,'2026-05-10 20:12:41'),(73,6,61,'2026-05-10 20:22:40'),(74,6,60,'2026-05-10 20:22:59'),(75,6,64,'2026-05-10 20:23:43'),(76,6,64,'2026-05-10 20:24:06'),(77,13,62,'2026-05-12 21:01:30'),(78,13,24,'2026-05-12 21:02:14'),(79,13,25,'2026-05-12 21:02:40'),(80,13,25,'2026-05-12 21:03:44'),(81,13,60,'2026-05-12 21:17:22'),(82,13,62,'2026-05-12 21:20:08'),(83,13,62,'2026-05-12 21:20:18'),(84,13,60,'2026-05-12 22:03:53'),(85,13,53,'2026-05-12 22:52:03'),(87,13,64,'2026-05-12 22:55:13'),(92,13,63,'2026-05-12 23:51:11'),(93,13,62,'2026-05-12 23:51:31'),(94,13,47,'2026-05-12 23:53:47'),(95,13,64,'2026-05-12 23:54:46'),(96,13,66,'2026-05-12 23:55:13'),(97,13,65,'2026-05-12 23:56:14'),(98,13,64,'2026-05-12 23:56:18'),(99,13,64,'2026-05-12 23:56:27'),(100,13,65,'2026-05-12 23:56:33'),(101,13,64,'2026-05-12 23:56:43'),(102,13,62,'2026-05-13 00:01:35'),(103,13,60,'2026-05-13 00:24:38'),(104,13,60,'2026-05-13 00:25:06'),(105,13,62,'2026-05-13 00:25:39'),(107,1,60,'2026-05-13 00:28:04'),(108,1,61,'2026-05-13 00:28:20'),(109,1,61,'2026-05-13 00:28:37'),(110,6,65,'2026-05-13 00:29:44'),(112,6,60,'2026-05-13 00:34:54'),(113,13,24,'2026-05-16 15:40:17'),(114,13,25,'2026-05-17 09:02:45'),(115,13,59,'2026-05-17 09:03:05'),(116,13,65,'2026-05-17 09:03:38'),(117,13,24,'2026-05-17 11:02:59'),(118,13,66,'2026-05-17 11:13:38'),(119,13,60,'2026-05-17 11:14:14'),(120,13,65,'2026-05-17 11:14:27'),(121,13,66,'2026-05-17 11:14:39'),(122,13,24,'2026-05-17 13:23:57'),(123,13,60,'2026-05-17 14:02:41'),(124,13,64,'2026-05-17 14:03:34'),(125,13,64,'2026-05-17 14:04:19'),(126,13,65,'2026-05-17 14:04:24'),(127,13,66,'2026-05-17 14:04:34'),(128,13,67,'2026-05-17 14:04:58'),(129,13,66,'2026-05-17 14:06:09'),(130,13,60,'2026-05-17 14:07:41'),(131,13,60,'2026-05-17 14:08:10'),(132,13,47,'2026-05-17 14:09:38'),(134,13,59,'2026-05-17 15:11:02'),(137,13,53,'2026-05-18 13:11:00'),(139,13,55,'2026-05-18 13:11:30'),(140,13,53,'2026-05-18 13:11:34'),(141,13,46,'2026-05-18 13:12:01'),(142,13,47,'2026-05-18 13:12:05'),(143,13,58,'2026-05-18 13:12:26'),(145,13,59,'2026-05-18 13:12:40'),(146,13,50,'2026-05-18 13:13:03'),(147,13,49,'2026-05-18 13:13:11'),(148,13,44,'2026-05-18 13:13:39'),(149,13,42,'2026-05-18 13:13:43'),(150,1,24,'2020-01-06 10:00:00'),(151,1,25,'2020-01-13 11:30:00'),(152,1,60,'2020-01-20 14:15:00'),(153,1,61,'2020-01-27 09:45:00'),(154,3,62,'2020-02-03 16:20:00'),(155,3,63,'2020-02-10 12:00:00'),(156,3,64,'2020-02-17 18:30:00'),(157,3,65,'2020-02-24 08:15:00'),(158,5,66,'2020-03-02 15:40:00'),(159,5,67,'2020-03-09 10:25:00'),(160,5,68,'2020-03-16 13:50:00'),(161,5,69,'2020-03-23 17:10:00'),(162,5,70,'2020-03-30 11:05:00'),(163,6,71,'2020-04-06 19:00:00'),(164,6,24,'2020-04-13 09:30:00'),(165,6,25,'2020-04-20 14:45:00'),(166,6,60,'2020-04-27 12:15:00'),(167,7,61,'2020-05-04 16:50:00'),(168,7,62,'2020-05-11 10:35:00'),(169,7,63,'2020-05-18 18:20:00'),(170,7,64,'2020-05-25 08:40:00'),(171,13,65,'2020-06-01 13:55:00'),(172,13,66,'2020-06-08 15:10:00'),(173,13,67,'2020-06-15 11:25:00'),(174,13,68,'2020-06-22 17:35:00'),(175,13,69,'2020-06-29 09:50:00'),(176,1,70,'2020-07-06 14:05:00'),(177,1,71,'2020-07-13 12:40:00'),(178,1,24,'2020-07-20 10:15:00'),(179,1,25,'2020-07-27 16:30:00'),(180,3,60,'2020-08-03 08:55:00'),(181,3,61,'2020-08-10 18:10:00'),(182,3,62,'2020-08-17 13:25:00'),(183,3,63,'2020-08-24 11:45:00'),(184,3,64,'2020-08-31 15:50:00'),(185,5,65,'2020-09-07 09:20:00'),(186,5,66,'2020-09-14 17:05:00'),(187,5,67,'2020-09-21 12:35:00'),(188,5,68,'2020-09-28 14:55:00'),(189,6,69,'2020-10-05 10:40:00'),(190,6,70,'2020-10-12 16:15:00'),(191,6,71,'2020-10-19 08:30:00'),(192,6,24,'2020-10-26 13:45:00'),(193,7,25,'2020-11-02 18:00:00'),(194,7,60,'2020-11-09 11:10:00'),(195,7,61,'2020-11-16 15:25:00'),(196,7,62,'2020-11-23 09:35:00'),(197,13,63,'2020-12-07 12:05:00'),(198,13,64,'2020-12-14 14:20:00'),(199,13,65,'2020-12-21 10:50:00'),(200,13,66,'2020-12-28 16:40:00'),(201,3,67,'2021-01-04 09:00:00'),(202,3,68,'2021-01-11 11:30:00'),(203,3,69,'2021-01-18 14:15:00'),(204,3,70,'2021-01-25 16:45:00'),(205,5,71,'2021-02-01 08:20:00'),(206,5,24,'2021-02-08 12:55:00'),(207,5,25,'2021-02-15 15:30:00'),(208,5,60,'2021-02-22 10:10:00'),(209,6,61,'2021-03-01 17:25:00'),(210,6,62,'2021-03-08 13:40:00'),(211,6,63,'2021-03-15 09:15:00'),(212,6,64,'2021-03-22 18:05:00'),(213,6,65,'2021-03-29 11:50:00'),(214,7,66,'2021-04-05 14:35:00'),(215,7,67,'2021-04-12 08:45:00'),(216,7,68,'2021-04-19 16:20:00'),(217,7,69,'2021-04-26 12:00:00'),(218,13,70,'2021-05-03 10:30:00'),(219,13,71,'2021-05-10 15:55:00'),(220,13,24,'2021-05-17 09:40:00'),(221,13,25,'2021-05-24 13:15:00'),(222,13,60,'2021-05-31 17:50:00'),(223,1,61,'2021-06-07 11:25:00'),(224,1,62,'2021-06-14 14:45:00'),(225,1,63,'2021-06-21 08:35:00'),(226,1,64,'2021-06-28 16:10:00'),(227,3,65,'2021-07-05 12:50:00'),(228,3,66,'2021-07-12 09:05:00'),(229,3,67,'2021-07-19 18:30:00'),(230,3,68,'2021-07-26 10:55:00'),(231,5,69,'2021-08-02 14:40:00'),(232,5,70,'2021-08-09 08:15:00'),(233,5,71,'2021-08-16 11:35:00'),(234,5,24,'2021-08-23 15:50:00'),(235,5,25,'2021-08-30 09:20:00'),(236,6,60,'2021-09-06 17:05:00'),(237,6,61,'2021-09-13 13:45:00'),(238,6,62,'2021-09-20 10:25:00'),(239,6,63,'2021-09-27 16:40:00'),(240,7,64,'2021-10-04 12:15:00'),(241,7,65,'2021-10-11 08:50:00'),(242,7,66,'2021-10-18 14:30:00'),(243,7,67,'2021-10-25 18:05:00'),(244,13,68,'2021-11-01 09:45:00'),(245,13,69,'2021-11-08 11:20:00'),(246,13,70,'2021-11-15 15:35:00'),(247,13,71,'2021-11-22 13:10:00'),(248,1,24,'2021-12-06 10:00:00'),(249,1,25,'2021-12-13 16:15:00'),(250,1,60,'2021-12-20 12:40:00'),(251,1,61,'2021-12-27 14:55:00'),(252,5,62,'2022-01-03 09:30:00'),(253,5,63,'2022-01-10 11:45:00'),(254,5,64,'2022-01-17 14:20:00'),(255,5,65,'2022-01-24 16:55:00'),(256,5,66,'2022-01-31 08:40:00'),(257,6,67,'2022-02-07 13:15:00'),(258,6,68,'2022-02-14 15:50:00'),(259,6,69,'2022-02-21 10:25:00'),(260,6,70,'2022-02-28 17:35:00'),(261,7,71,'2022-03-07 12:10:00'),(262,7,24,'2022-03-14 09:45:00'),(263,7,25,'2022-03-21 14:55:00'),(264,7,60,'2022-03-28 16:30:00'),(265,13,61,'2022-04-04 11:20:00'),(266,13,62,'2022-04-11 08:35:00'),(267,13,63,'2022-04-18 15:40:00'),(268,13,64,'2022-04-25 13:05:00'),(269,1,65,'2022-05-02 17:25:00'),(270,1,66,'2022-05-09 10:15:00'),(271,1,67,'2022-05-16 14:50:00'),(272,1,68,'2022-05-23 09:30:00'),(273,1,69,'2022-05-30 16:45:00'),(274,3,70,'2022-06-06 12:25:00'),(275,3,71,'2022-06-13 08:55:00'),(276,3,24,'2022-06-20 15:10:00'),(277,3,25,'2022-06-27 13:40:00'),(278,5,60,'2022-07-04 09:05:00'),(279,5,61,'2022-07-11 17:35:00'),(280,5,62,'2022-07-18 11:55:00'),(281,5,63,'2022-07-25 14:20:00'),(282,6,64,'2022-08-01 08:30:00'),(283,6,65,'2022-08-08 16:15:00'),(284,6,66,'2022-08-15 10:45:00'),(285,6,67,'2022-08-22 13:50:00'),(286,6,68,'2022-08-29 18:00:00'),(287,7,69,'2022-09-05 09:40:00'),(288,7,70,'2022-09-12 14:25:00'),(289,7,71,'2022-09-19 11:15:00'),(290,7,24,'2022-09-26 16:55:00'),(291,13,25,'2022-10-03 08:10:00'),(292,13,60,'2022-10-10 12:30:00'),(293,13,61,'2022-10-17 15:55:00'),(294,13,62,'2022-10-24 10:20:00'),(295,1,63,'2022-11-07 17:40:00'),(296,1,64,'2022-11-14 09:25:00'),(297,1,65,'2022-11-21 13:50:00'),(298,1,66,'2022-11-28 11:35:00'),(299,3,67,'2022-12-05 14:45:00'),(300,3,68,'2022-12-12 16:10:00'),(301,3,69,'2022-12-19 08:55:00'),(302,3,70,'2022-12-26 12:25:00'),(303,6,71,'2023-01-02 10:30:00'),(304,6,24,'2023-01-09 15:45:00'),(305,6,25,'2023-01-16 09:15:00'),(306,6,60,'2023-01-23 13:55:00'),(307,6,61,'2023-01-30 17:20:00'),(308,7,62,'2023-02-06 11:40:00'),(309,7,63,'2023-02-13 08:25:00'),(310,7,64,'2023-02-20 14:35:00'),(311,7,65,'2023-02-27 16:50:00'),(312,13,66,'2023-03-06 09:05:00'),(313,13,67,'2023-03-13 12:55:00'),(314,13,68,'2023-03-20 15:30:00'),(315,13,69,'2023-03-27 10:45:00'),(316,1,70,'2023-04-03 17:15:00'),(317,1,71,'2023-04-10 08:40:00'),(318,1,24,'2023-04-17 13:25:00'),(319,1,25,'2023-04-24 11:10:00'),(320,3,60,'2023-05-01 14:55:00'),(321,3,61,'2023-05-08 09:35:00'),(322,3,62,'2023-05-15 16:20:00'),(323,3,63,'2023-05-22 12:05:00'),(324,3,64,'2023-05-29 10:50:00'),(325,5,65,'2023-06-05 15:25:00'),(326,5,66,'2023-06-12 08:15:00'),(327,5,67,'2023-06-19 13:45:00'),(328,5,68,'2023-06-26 17:30:00'),(329,6,69,'2023-07-03 11:20:00'),(330,6,70,'2023-07-10 09:55:00'),(331,6,71,'2023-07-17 14:40:00'),(332,6,24,'2023-07-24 16:10:00'),(333,7,25,'2023-07-31 08:35:00'),(334,7,60,'2023-08-07 12:50:00'),(335,7,61,'2023-08-14 15:15:00'),(336,7,62,'2023-08-21 10:30:00'),(337,7,63,'2023-08-28 17:45:00'),(338,13,64,'2023-09-04 09:10:00'),(339,13,65,'2023-09-11 14:25:00'),(340,13,66,'2023-09-18 11:55:00'),(341,13,67,'2023-09-25 16:40:00'),(342,1,68,'2023-10-02 08:50:00'),(343,1,69,'2023-10-09 13:35:00'),(344,1,70,'2023-10-16 15:55:00'),(345,1,71,'2023-10-23 10:15:00'),(346,3,24,'2023-11-06 17:30:00'),(347,3,25,'2023-11-13 09:45:00'),(348,3,60,'2023-11-20 14:20:00'),(349,3,61,'2023-11-27 12:05:00'),(350,5,62,'2023-12-04 16:35:00'),(351,5,63,'2023-12-11 08:25:00'),(352,5,64,'2023-12-18 11:50:00'),(353,5,65,'2023-12-25 15:10:00'),(354,7,66,'2024-01-01 10:30:00'),(355,7,67,'2024-01-08 14:45:00'),(356,7,68,'2024-01-15 09:20:00'),(357,7,69,'2024-01-22 16:55:00'),(358,7,70,'2024-01-29 12:10:00'),(359,13,71,'2024-02-05 08:40:00'),(360,13,24,'2024-02-12 15:35:00'),(361,13,25,'2024-02-19 11:25:00'),(362,13,60,'2024-02-26 13:50:00'),(363,1,61,'2024-03-04 17:15:00'),(364,1,62,'2024-03-11 09:05:00'),(365,1,63,'2024-03-18 14:30:00'),(366,1,64,'2024-03-25 10:45:00'),(367,3,65,'2024-04-01 16:20:00'),(368,3,66,'2024-04-08 08:55:00'),(369,3,67,'2024-04-15 13:35:00'),(370,3,68,'2024-04-22 15:50:00'),(371,5,69,'2024-05-06 11:15:00'),(372,5,70,'2024-05-13 09:40:00'),(373,5,71,'2024-05-20 14:25:00'),(374,5,24,'2024-05-27 17:05:00'),(375,6,25,'2024-06-03 10:10:00'),(376,6,60,'2024-06-10 15:30:00'),(377,6,61,'2024-06-17 08:45:00'),(378,6,62,'2024-06-24 12:55:00'),(379,7,63,'2024-07-01 16:40:00'),(380,7,64,'2024-07-08 09:25:00'),(381,7,65,'2024-07-15 14:15:00'),(382,7,66,'2024-07-22 11:35:00'),(383,7,67,'2024-07-29 17:50:00'),(384,13,68,'2024-08-05 08:30:00'),(385,13,69,'2024-08-12 13:45:00'),(386,13,70,'2024-08-19 15:55:00'),(387,13,71,'2024-08-26 10:20:00'),(388,1,24,'2024-09-02 14:05:00'),(389,1,25,'2024-09-09 09:50:00'),(390,1,60,'2024-09-16 16:35:00'),(391,1,61,'2024-09-23 11:15:00'),(392,3,62,'2024-10-07 12:40:00'),(393,3,63,'2024-10-14 08:15:00'),(394,3,64,'2024-10-21 15:25:00'),(395,3,65,'2024-10-28 17:30:00'),(396,5,66,'2024-11-04 10:55:00'),(397,5,67,'2024-11-11 14:20:00'),(398,5,68,'2024-11-18 09:35:00'),(399,5,69,'2024-11-25 13:50:00'),(400,6,70,'2024-12-02 16:15:00'),(401,6,71,'2024-12-09 08:40:00'),(402,6,24,'2024-12-16 11:55:00'),(403,6,25,'2024-12-23 15:10:00'),(404,6,60,'2024-12-30 17:45:00'),(405,13,61,'2025-01-06 09:20:00'),(406,13,62,'2025-01-13 14:35:00'),(407,13,63,'2025-01-20 11:50:00'),(408,13,64,'2025-01-27 16:05:00'),(409,1,65,'2025-02-03 08:25:00'),(410,1,66,'2025-02-10 13:40:00'),(411,1,67,'2025-02-17 15:55:00'),(412,1,68,'2025-02-24 10:15:00'),(413,3,69,'2025-03-03 17:30:00'),(414,3,70,'2025-03-10 09:45:00'),(415,3,71,'2025-03-17 14:20:00'),(416,3,24,'2025-03-24 12:35:00'),(417,3,25,'2025-03-31 16:50:00'),(418,5,60,'2025-04-07 08:10:00'),(419,5,61,'2025-04-14 11:55:00'),(420,5,62,'2025-04-21 15:25:00'),(421,5,63,'2025-04-28 09:40:00'),(422,6,64,'2025-05-05 13:50:00'),(423,6,65,'2025-05-12 16:15:00'),(424,6,66,'2025-05-19 10:30:00'),(425,6,67,'2025-05-26 14:45:00'),(426,7,68,'2025-06-02 09:05:00'),(427,7,69,'2025-06-09 12:25:00'),(428,7,70,'2025-06-16 17:35:00'),(429,7,71,'2025-06-23 08:55:00'),(430,7,24,'2025-06-30 15:10:00'),(431,13,25,'2025-07-07 11:20:00'),(432,13,60,'2025-07-14 14:40:00'),(433,13,61,'2025-07-21 09:15:00'),(434,13,62,'2025-07-28 16:30:00'),(435,1,63,'2025-08-04 10:45:00'),(436,1,64,'2025-08-11 13:55:00'),(437,1,65,'2025-08-18 08:35:00'),(438,1,66,'2025-08-25 15:50:00'),(439,3,67,'2025-09-01 12:05:00'),(440,3,68,'2025-09-08 17:25:00'),(441,3,69,'2025-09-15 09:40:00'),(442,3,70,'2025-09-22 14:55:00'),(443,3,71,'2025-09-29 11:10:00'),(444,5,24,'2025-10-06 16:20:00'),(445,5,25,'2025-10-13 08:45:00'),(446,5,60,'2025-10-20 13:30:00'),(447,5,61,'2025-10-27 15:55:00'),(448,6,62,'2025-11-03 10:15:00'),(449,6,63,'2025-11-10 14:35:00'),(450,6,64,'2025-11-17 09:25:00'),(451,6,65,'2025-11-24 17:45:00'),(452,7,66,'2025-12-01 12:50:00'),(453,7,67,'2025-12-08 08:20:00'),(454,7,68,'2025-12-15 16:05:00'),(455,7,69,'2025-12-22 11:35:00'),(456,7,70,'2025-12-29 14:55:00'),(457,13,71,'2026-01-05 09:15:00'),(458,13,24,'2026-01-12 13:45:00'),(459,13,25,'2026-01-19 16:30:00'),(460,13,60,'2026-01-26 10:55:00'),(461,1,61,'2026-02-02 14:20:00'),(462,1,62,'2026-02-09 08:40:00'),(463,1,63,'2026-02-16 11:50:00'),(464,1,64,'2026-02-23 17:10:00'),(465,3,65,'2026-03-02 12:25:00'),(466,3,66,'2026-03-09 09:35:00'),(467,3,67,'2026-03-16 15:45:00'),(468,3,68,'2026-03-23 10:15:00'),(469,3,69,'2026-03-30 13:55:00'),(470,5,70,'2026-04-06 16:25:00'),(471,5,71,'2026-04-13 08:55:00'),(472,5,24,'2026-04-20 14:05:00'),(473,5,25,'2026-04-27 11:35:00'),(474,6,60,'2026-05-04 09:20:00'),(475,6,61,'2026-05-11 13:40:00'),(476,6,62,'2026-05-18 15:55:00'),(477,6,63,'2026-05-25 10:30:00'),(478,7,64,'2026-06-01 17:15:00'),(479,7,65,'2026-06-08 08:35:00'),(480,7,66,'2026-06-15 12:45:00'),(481,7,67,'2026-06-22 14:55:00'),(482,7,68,'2026-06-29 09:25:00'),(483,13,69,'2026-07-06 16:10:00'),(484,13,70,'2026-07-13 11:30:00'),(485,13,71,'2026-07-20 13:50:00'),(486,13,24,'2026-07-27 08:45:00'),(487,1,25,'2026-08-03 15:20:00'),(488,1,60,'2026-08-10 10:05:00'),(489,1,61,'2026-08-17 14:35:00'),(490,1,62,'2026-08-24 09:55:00'),(491,1,63,'2026-08-31 16:40:00'),(492,3,64,'2026-09-07 12:15:00'),(493,3,65,'2026-09-14 08:30:00'),(494,3,66,'2026-09-21 13:45:00'),(495,3,67,'2026-09-28 17:25:00'),(496,5,68,'2026-10-05 09:10:00'),(497,5,69,'2026-10-12 14:55:00'),(498,5,70,'2026-10-19 11:40:00'),(499,5,71,'2026-10-26 16:15:00'),(500,6,24,'2026-11-02 08:20:00'),(501,6,25,'2026-11-09 13:35:00'),(502,6,60,'2026-11-16 15:50:00'),(503,6,61,'2026-11-23 10:05:00'),(504,7,62,'2026-12-07 17:30:00'),(505,7,63,'2026-12-14 09:45:00'),(506,7,64,'2026-12-21 14:15:00'),(507,7,65,'2026-12-28 11:55:00'),(508,1,42,'2020-01-06 20:00:00'),(509,1,44,'2020-01-13 21:30:00'),(510,1,46,'2020-01-20 19:15:00'),(511,1,47,'2020-01-27 22:45:00'),(512,3,49,'2020-02-03 18:20:00'),(513,3,50,'2020-02-10 20:00:00'),(514,3,53,'2020-02-17 19:30:00'),(515,3,55,'2020-02-24 21:15:00'),(516,5,58,'2020-03-02 22:40:00'),(517,5,59,'2020-03-09 18:25:00'),(518,5,42,'2020-03-16 20:50:00'),(519,5,44,'2020-03-23 19:10:00'),(520,5,46,'2020-03-30 21:35:00'),(521,6,47,'2020-04-06 22:00:00'),(522,6,49,'2020-04-13 18:30:00'),(523,6,50,'2020-04-20 20:45:00'),(524,6,53,'2020-04-27 19:20:00'),(525,7,55,'2020-05-04 21:50:00'),(526,7,58,'2020-05-11 18:15:00'),(527,7,59,'2020-05-18 22:25:00'),(528,7,42,'2020-05-25 20:40:00'),(529,13,44,'2020-06-01 19:55:00'),(530,13,46,'2020-06-08 21:10:00'),(531,13,47,'2020-06-15 18:35:00'),(532,13,49,'2020-06-22 22:50:00'),(533,13,50,'2020-06-29 20:05:00'),(534,1,53,'2020-07-06 19:40:00'),(535,1,55,'2020-07-13 21:55:00'),(536,1,58,'2020-07-20 18:10:00'),(537,1,59,'2020-07-27 22:30:00'),(538,3,42,'2020-08-03 20:15:00'),(539,3,44,'2020-08-10 19:45:00'),(540,3,46,'2020-08-17 21:30:00'),(541,3,47,'2020-08-24 18:55:00'),(542,3,49,'2020-08-31 22:20:00'),(543,5,50,'2020-09-07 20:35:00'),(544,5,53,'2020-09-14 19:05:00'),(545,5,55,'2020-09-21 21:50:00'),(546,5,58,'2020-09-28 18:25:00'),(547,6,59,'2020-10-05 22:40:00'),(548,6,42,'2020-10-12 20:10:00'),(549,6,44,'2020-10-19 19:35:00'),(550,6,46,'2020-10-26 21:55:00'),(551,7,47,'2020-11-02 18:45:00'),(552,7,49,'2020-11-09 22:15:00'),(553,7,50,'2020-11-16 20:30:00'),(554,7,53,'2020-11-23 19:50:00'),(555,13,55,'2020-12-07 21:05:00'),(556,13,58,'2020-12-14 18:20:00'),(557,13,59,'2020-12-21 22:35:00'),(558,13,42,'2020-12-28 20:50:00'),(559,3,44,'2021-01-04 19:15:00'),(560,3,46,'2021-01-11 21:40:00'),(561,3,47,'2021-01-18 18:55:00'),(562,3,49,'2021-01-25 22:10:00'),(563,5,50,'2021-02-01 20:25:00'),(564,5,53,'2021-02-08 19:50:00'),(565,5,55,'2021-02-15 21:35:00'),(566,5,58,'2021-02-22 18:05:00'),(567,6,59,'2021-03-01 22:30:00'),(568,6,42,'2021-03-08 20:45:00'),(569,6,44,'2021-03-15 19:10:00'),(570,6,46,'2021-03-22 21:55:00'),(571,6,47,'2021-03-29 18:35:00'),(572,7,49,'2021-04-05 22:50:00'),(573,7,50,'2021-04-12 20:15:00'),(574,7,53,'2021-04-19 19:40:00'),(575,7,55,'2021-04-26 21:25:00'),(576,13,58,'2021-05-03 18:50:00'),(577,13,59,'2021-05-10 22:05:00'),(578,13,42,'2021-05-17 20:30:00'),(579,13,44,'2021-05-24 19:55:00'),(580,13,46,'2021-05-31 21:45:00'),(581,1,47,'2021-06-07 18:25:00'),(582,1,49,'2021-06-14 22:40:00'),(583,1,50,'2021-06-21 20:05:00'),(584,1,53,'2021-06-28 19:30:00'),(585,3,55,'2021-07-05 21:15:00'),(586,3,58,'2021-07-12 18:45:00'),(587,3,59,'2021-07-19 22:55:00'),(588,3,42,'2021-07-26 20:20:00'),(589,5,44,'2021-08-02 19:35:00'),(590,5,46,'2021-08-09 21:50:00'),(591,5,47,'2021-08-16 18:10:00'),(592,5,49,'2021-08-23 22:25:00'),(593,5,50,'2021-08-30 20:40:00'),(594,6,53,'2021-09-06 19:55:00'),(595,6,55,'2021-09-13 21:30:00'),(596,6,58,'2021-09-20 18:55:00'),(597,6,59,'2021-09-27 22:15:00'),(598,7,42,'2021-10-04 20:35:00'),(599,7,44,'2021-10-11 19:05:00'),(600,7,46,'2021-10-18 21:45:00'),(601,7,47,'2021-10-25 18:25:00'),(602,13,49,'2021-11-01 22:50:00'),(603,13,50,'2021-11-08 20:10:00'),(604,13,53,'2021-11-15 19:35:00'),(605,13,55,'2021-11-22 21:55:00'),(606,1,58,'2021-12-06 18:20:00'),(607,1,59,'2021-12-13 22:40:00'),(608,1,42,'2021-12-20 20:05:00'),(609,1,44,'2021-12-27 19:30:00'),(610,5,46,'2022-01-03 21:15:00'),(611,5,47,'2022-01-10 18:45:00'),(612,5,49,'2022-01-17 22:30:00'),(613,5,50,'2022-01-24 20:55:00'),(614,5,53,'2022-01-31 19:25:00'),(615,6,55,'2022-02-07 21:40:00'),(616,6,58,'2022-02-14 18:05:00'),(617,6,59,'2022-02-21 22:55:00'),(618,6,42,'2022-02-28 20:35:00'),(619,7,44,'2022-03-07 19:50:00'),(620,7,46,'2022-03-14 21:25:00'),(621,7,47,'2022-03-21 18:15:00'),(622,7,49,'2022-03-28 22:45:00'),(623,13,50,'2022-04-04 20:10:00'),(624,13,53,'2022-04-11 19:35:00'),(625,13,55,'2022-04-18 21:55:00'),(626,13,58,'2022-04-25 18:30:00'),(627,1,59,'2022-05-02 22:50:00'),(628,1,42,'2022-05-09 20:15:00'),(629,1,44,'2022-05-16 19:40:00'),(630,1,46,'2022-05-23 21:25:00'),(631,1,47,'2022-05-30 18:55:00'),(632,3,49,'2022-06-06 22:10:00'),(633,3,50,'2022-06-13 20:45:00'),(634,3,53,'2022-06-20 19:05:00'),(635,3,55,'2022-06-27 21:35:00'),(636,5,58,'2022-07-04 18:20:00'),(637,5,59,'2022-07-11 22:40:00'),(638,5,42,'2022-07-18 20:05:00'),(639,5,44,'2022-07-25 19:30:00'),(640,6,46,'2022-08-01 21:55:00'),(641,6,47,'2022-08-08 18:35:00'),(642,6,49,'2022-08-15 22:25:00'),(643,6,50,'2022-08-22 20:50:00'),(644,6,53,'2022-08-29 19:15:00'),(645,7,55,'2022-09-05 21:45:00'),(646,7,58,'2022-09-12 18:10:00'),(647,7,59,'2022-09-19 22:30:00'),(648,7,42,'2022-09-26 20:55:00'),(649,13,44,'2022-10-03 19:20:00'),(650,13,46,'2022-10-10 21:40:00'),(651,13,47,'2022-10-17 18:05:00'),(652,13,49,'2022-10-24 22:55:00'),(653,1,50,'2022-11-07 20:30:00'),(654,1,53,'2022-11-14 19:55:00'),(655,1,55,'2022-11-21 21:25:00'),(656,1,58,'2022-11-28 18:45:00'),(657,3,59,'2022-12-05 22:15:00'),(658,3,42,'2022-12-12 20:40:00'),(659,3,44,'2022-12-19 19:05:00'),(660,3,46,'2022-12-26 21:50:00'),(661,6,47,'2023-01-02 18:25:00'),(662,6,49,'2023-01-09 22:35:00'),(663,6,50,'2023-01-16 20:00:00'),(664,6,53,'2023-01-23 19:30:00'),(665,6,55,'2023-01-30 21:55:00'),(666,7,58,'2023-02-06 18:15:00'),(667,7,59,'2023-02-13 22:45:00'),(668,7,42,'2023-02-20 20:25:00'),(669,7,44,'2023-02-27 19:50:00'),(670,13,46,'2023-03-06 21:35:00'),(671,13,47,'2023-03-13 18:55:00'),(672,13,49,'2023-03-20 22:10:00'),(673,13,50,'2023-03-27 20:45:00'),(674,1,53,'2023-04-03 19:05:00'),(675,1,55,'2023-04-10 21:30:00'),(676,1,58,'2023-04-17 18:40:00'),(677,1,59,'2023-04-24 22:55:00'),(678,3,42,'2023-05-01 20:20:00'),(679,3,44,'2023-05-08 19:45:00'),(680,3,46,'2023-05-15 21:15:00'),(681,3,47,'2023-05-22 18:35:00'),(682,3,49,'2023-05-29 22:50:00'),(683,5,50,'2023-06-05 20:10:00'),(684,5,53,'2023-06-12 19:30:00'),(685,5,55,'2023-06-19 21:55:00'),(686,5,58,'2023-06-26 18:25:00'),(687,6,59,'2023-07-03 22:40:00'),(688,6,42,'2023-07-10 20:05:00'),(689,6,44,'2023-07-17 19:25:00'),(690,6,46,'2023-07-24 21:50:00'),(691,7,47,'2023-07-31 18:15:00'),(692,7,49,'2023-08-07 22:30:00'),(693,7,50,'2023-08-14 20:55:00'),(694,7,53,'2023-08-21 19:20:00'),(695,7,55,'2023-08-28 21:45:00'),(696,13,58,'2023-09-04 18:10:00'),(697,13,59,'2023-09-11 22:35:00'),(698,13,42,'2023-09-18 20:00:00'),(699,13,44,'2023-09-25 19:25:00'),(700,1,46,'2023-10-02 21:50:00'),(701,1,47,'2023-10-09 18:35:00'),(702,1,49,'2023-10-16 22:55:00'),(703,1,50,'2023-10-23 20:20:00'),(704,3,53,'2023-11-06 19:45:00'),(705,3,55,'2023-11-13 21:15:00'),(706,3,58,'2023-11-20 18:40:00'),(707,3,59,'2023-11-27 22:30:00'),(708,5,42,'2023-12-04 20:55:00'),(709,5,44,'2023-12-11 19:15:00'),(710,5,46,'2023-12-18 21:35:00'),(711,5,47,'2023-12-25 18:55:00'),(712,7,49,'2024-01-01 22:10:00'),(713,7,50,'2024-01-08 20:45:00'),(714,7,53,'2024-01-15 19:05:00'),(715,7,55,'2024-01-22 21:30:00'),(716,7,58,'2024-01-29 18:20:00'),(717,13,59,'2024-02-05 22:40:00'),(718,13,42,'2024-02-12 20:25:00'),(719,13,44,'2024-02-19 19:50:00'),(720,13,46,'2024-02-26 21:55:00'),(721,1,47,'2024-03-04 18:35:00'),(722,1,49,'2024-03-11 22:50:00'),(723,1,50,'2024-03-18 20:15:00'),(724,1,53,'2024-03-25 19:40:00'),(725,3,55,'2024-04-01 21:25:00'),(726,3,58,'2024-04-08 18:55:00'),(727,3,59,'2024-04-15 22:05:00'),(728,3,42,'2024-04-22 20:30:00'),(729,5,44,'2024-05-06 19:55:00'),(730,5,46,'2024-05-13 21:20:00'),(731,5,47,'2024-05-20 18:45:00'),(732,5,49,'2024-05-27 22:35:00'),(733,6,50,'2024-06-03 20:10:00'),(734,6,53,'2024-06-10 19:30:00'),(735,6,55,'2024-06-17 21:55:00'),(736,6,58,'2024-06-24 18:25:00'),(737,7,59,'2024-07-01 22:50:00'),(738,7,42,'2024-07-08 20:15:00'),(739,7,44,'2024-07-15 19:40:00'),(740,7,46,'2024-07-22 21:05:00'),(741,7,47,'2024-07-29 18:30:00'),(742,13,49,'2024-08-05 22:55:00'),(743,13,50,'2024-08-12 20:25:00'),(744,13,53,'2024-08-19 19:50:00'),(745,13,55,'2024-08-26 21:15:00'),(746,1,58,'2024-09-02 18:40:00'),(747,1,59,'2024-09-09 22:30:00'),(748,1,42,'2024-09-16 20:55:00'),(749,1,44,'2024-09-23 19:20:00'),(750,3,46,'2024-10-07 21:45:00'),(751,3,47,'2024-10-14 18:15:00'),(752,3,49,'2024-10-21 22:35:00'),(753,3,50,'2024-10-28 20:00:00'),(754,5,53,'2024-11-04 19:25:00'),(755,5,55,'2024-11-11 21:55:00'),(756,5,58,'2024-11-18 18:45:00'),(757,5,59,'2024-11-25 22:10:00'),(758,6,42,'2024-12-02 20:35:00'),(759,6,44,'2024-12-09 19:55:00'),(760,6,46,'2024-12-16 21:20:00'),(761,6,47,'2024-12-23 18:05:00'),(762,6,49,'2024-12-30 22:45:00'),(763,13,50,'2025-01-06 20:15:00'),(764,13,53,'2025-01-13 19:40:00'),(765,13,55,'2025-01-20 21:55:00'),(766,13,58,'2025-01-27 18:30:00'),(767,1,59,'2025-02-03 22:50:00'),(768,1,42,'2025-02-10 20:25:00'),(769,1,44,'2025-02-17 19:50:00'),(770,1,46,'2025-02-24 21:15:00'),(771,3,47,'2025-03-03 18:35:00'),(772,3,49,'2025-03-10 22:40:00'),(773,3,50,'2025-03-17 20:05:00'),(774,3,53,'2025-03-24 19:30:00'),(775,3,55,'2025-03-31 21:55:00'),(776,5,58,'2025-04-07 18:25:00'),(777,5,59,'2025-04-14 22:45:00'),(778,5,42,'2025-04-21 20:10:00'),(779,5,44,'2025-04-28 19:35:00'),(780,6,46,'2025-05-05 21:50:00'),(781,6,47,'2025-05-12 18:15:00'),(782,6,49,'2025-05-19 22:30:00'),(783,6,50,'2025-05-26 20:55:00'),(784,7,53,'2025-06-02 19:20:00'),(785,7,55,'2025-06-09 21:45:00'),(786,7,58,'2025-06-16 18:10:00'),(787,7,59,'2025-06-23 22:35:00'),(788,7,42,'2025-06-30 20:00:00'),(789,13,44,'2025-07-07 19:25:00'),(790,13,46,'2025-07-14 21:50:00'),(791,13,47,'2025-07-21 18:15:00'),(792,13,49,'2025-07-28 22:40:00'),(793,1,50,'2025-08-04 20:05:00'),(794,1,53,'2025-08-11 19:30:00'),(795,1,55,'2025-08-18 21:55:00'),(796,1,58,'2025-08-25 18:25:00'),(797,3,59,'2025-09-01 22:45:00'),(798,3,42,'2025-09-08 20:10:00'),(799,3,44,'2025-09-15 19:35:00'),(800,3,46,'2025-09-22 21:00:00'),(801,3,47,'2025-09-29 18:30:00'),(802,5,49,'2025-10-06 22:55:00'),(803,5,50,'2025-10-13 20:25:00'),(804,5,53,'2025-10-20 19:45:00'),(805,5,55,'2025-10-27 21:15:00'),(806,6,58,'2025-11-03 18:35:00'),(807,6,59,'2025-11-10 22:50:00'),(808,6,42,'2025-11-17 20:15:00'),(809,6,44,'2025-11-24 19:40:00'),(810,7,46,'2025-12-01 21:55:00'),(811,7,47,'2025-12-08 18:20:00'),(812,7,49,'2025-12-15 22:35:00'),(813,7,50,'2025-12-22 20:00:00'),(814,7,53,'2025-12-29 19:25:00'),(815,13,55,'2026-01-05 21:50:00'),(816,13,58,'2026-01-12 18:15:00'),(817,13,59,'2026-01-19 22:40:00'),(818,13,42,'2026-01-26 20:05:00'),(819,1,44,'2026-02-02 19:30:00'),(820,1,46,'2026-02-09 21:55:00'),(821,1,47,'2026-02-16 18:25:00'),(822,1,49,'2026-02-23 22:45:00'),(823,3,50,'2026-03-02 20:10:00'),(824,3,53,'2026-03-09 19:35:00'),(825,3,55,'2026-03-16 21:00:00'),(826,3,58,'2026-03-23 18:30:00'),(827,3,59,'2026-03-30 22:55:00'),(828,5,42,'2026-04-06 20:25:00'),(829,5,44,'2026-04-13 19:50:00'),(830,5,46,'2026-04-20 21:15:00'),(831,5,47,'2026-04-27 18:40:00'),(832,6,49,'2026-05-04 22:35:00'),(833,6,50,'2026-05-11 20:00:00'),(834,6,53,'2026-05-18 19:25:00'),(835,6,55,'2026-05-25 21:50:00'),(836,7,58,'2026-06-01 18:15:00'),(837,7,59,'2026-06-08 22:40:00'),(838,7,42,'2026-06-15 20:05:00'),(839,7,44,'2026-06-22 19:30:00'),(840,7,46,'2026-06-29 21:55:00'),(841,13,47,'2026-07-06 18:25:00'),(842,13,49,'2026-07-13 22:45:00'),(843,13,50,'2026-07-20 20:10:00'),(844,13,53,'2026-07-27 19:35:00'),(845,1,55,'2026-08-03 21:00:00'),(846,1,58,'2026-08-10 18:30:00'),(847,1,59,'2026-08-17 22:55:00'),(848,1,42,'2026-08-24 20:25:00'),(849,1,44,'2026-08-31 19:50:00'),(850,3,46,'2026-09-07 21:15:00'),(851,3,47,'2026-09-14 18:40:00'),(852,3,49,'2026-09-21 22:35:00'),(853,3,50,'2026-09-28 20:00:00'),(854,5,53,'2026-10-05 19:25:00'),(855,5,55,'2026-10-12 21:50:00'),(856,5,58,'2026-10-19 18:15:00'),(857,5,59,'2026-10-26 22:40:00'),(858,6,42,'2026-11-02 20:05:00'),(859,6,44,'2026-11-09 19:30:00'),(860,6,46,'2026-11-16 21:55:00'),(861,6,47,'2026-11-23 18:25:00'),(862,7,49,'2026-12-07 22:45:00'),(863,7,50,'2026-12-14 20:10:00'),(864,7,53,'2026-12-21 19:35:00'),(865,7,55,'2026-12-28 21:00:00'),(866,13,24,'2026-05-18 16:47:39'),(867,13,25,'2026-05-18 16:48:01'),(868,14,70,'2026-05-18 16:51:56'),(869,14,70,'2026-05-18 16:52:17'),(870,14,70,'2026-05-18 16:52:38'),(871,14,71,'2026-05-18 16:53:10'),(872,14,71,'2026-05-18 16:53:26'),(873,14,70,'2026-05-18 16:53:36'),(874,14,71,'2026-05-18 16:54:16'),(875,14,70,'2026-05-18 16:54:23'),(876,14,71,'2026-05-18 16:54:31'),(877,14,70,'2026-05-18 16:54:42'),(878,14,71,'2026-05-18 16:54:47'),(879,14,61,'2026-05-18 16:57:14'),(880,14,61,'2026-05-18 16:57:30'),(881,14,60,'2026-05-18 16:57:34'),(882,14,60,'2026-05-18 16:57:44'),(883,14,69,'2026-05-18 16:58:08'),(884,14,69,'2026-05-18 16:58:14'),(885,14,58,'2026-05-18 16:59:09'),(886,14,58,'2026-05-18 16:59:21'),(887,14,58,'2026-05-18 16:59:27'),(888,14,59,'2026-05-18 16:59:44'),(889,14,63,'2026-05-18 17:00:22'),(890,14,63,'2026-05-18 17:00:50'),(891,14,64,'2026-05-18 17:16:55'),(892,14,65,'2026-05-18 17:17:04'),(893,14,64,'2026-05-18 17:17:21'),(894,14,65,'2026-05-18 17:17:25'),(895,14,64,'2026-05-18 17:17:30'),(896,14,64,'2026-05-18 17:17:34'),(897,14,64,'2026-05-18 17:17:39'),(898,14,65,'2026-05-18 17:17:42'),(899,14,65,'2026-05-18 17:17:50'),(900,14,62,'2026-05-18 17:18:51'),(901,14,63,'2026-05-18 17:18:57'),(902,14,46,'2026-05-18 17:19:26'),(903,14,47,'2026-05-18 17:19:41'),(904,14,63,'2026-05-18 17:20:21'),(905,14,65,'2026-05-18 17:20:32'),(906,14,63,'2026-05-18 17:20:37'),(907,14,65,'2026-05-18 17:20:43'),(908,14,65,'2026-05-18 17:21:00'),(909,14,63,'2026-05-18 17:21:13'),(910,14,46,'2026-05-18 17:21:37'),(911,14,58,'2026-05-18 17:21:58'),(912,14,63,'2026-05-18 17:22:27'),(913,14,65,'2026-05-18 17:22:38'),(914,14,47,'2026-05-18 17:22:46'),(915,14,46,'2026-05-18 17:22:53'),(916,14,58,'2026-05-18 17:22:58'),(917,14,63,'2026-05-18 17:23:04'),(918,14,63,'2026-05-18 17:32:01'),(919,14,65,'2026-05-18 17:32:05'),(920,14,65,'2026-05-18 17:32:13'),(921,14,63,'2026-05-18 17:32:20'),(922,14,46,'2026-05-18 17:32:29'),(923,14,58,'2026-05-18 17:32:38'),(924,14,46,'2026-05-18 17:32:47'),(925,14,79,'2026-05-18 18:40:21'),(926,14,79,'2026-05-18 18:41:12'),(927,14,79,'2026-05-18 18:42:04'),(928,14,78,'2026-05-18 18:44:09'),(929,14,78,'2026-05-18 19:03:20'),(930,14,79,'2026-05-18 19:04:23'),(931,14,79,'2026-05-18 19:05:24'),(932,14,79,'2026-05-18 19:06:45'),(933,14,78,'2026-05-18 19:07:15'),(934,14,65,'2026-05-18 19:07:35'),(935,14,68,'2026-05-18 19:07:56'),(936,14,66,'2026-05-18 19:08:15'),(937,14,78,'2026-05-18 19:51:37'),(938,14,65,'2026-05-18 19:51:59'),(939,15,25,'2026-05-18 22:56:29'),(940,15,24,'2026-05-18 22:56:50'),(941,15,79,'2026-05-18 22:57:33'),(942,15,25,'2026-05-18 22:58:28'),(943,15,78,'2026-05-18 23:00:12'),(944,15,47,'2026-05-18 23:00:45'),(945,15,78,'2026-05-18 23:00:49'),(946,13,60,'2026-05-19 08:08:46'),(947,13,61,'2026-05-19 08:09:04'),(948,13,60,'2026-05-19 08:09:09'),(949,13,61,'2026-05-19 08:09:11'),(950,14,65,'2026-05-19 08:09:47'),(951,14,79,'2026-05-19 08:10:48'),(952,14,79,'2026-05-19 08:11:30'),(953,13,60,'2026-05-19 13:55:18'),(954,13,42,'2026-05-19 13:56:50'),(955,13,78,'2026-05-19 14:03:07'),(956,14,78,'2026-05-19 14:03:38'),(957,14,79,'2026-05-19 14:04:50'),(958,14,79,'2026-05-19 14:05:16');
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
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Oier','Iturralde','Euskera','oier_premium','123','2000-01-01','2026-05-05','PREMIUM','2027-05-05'),(2,'Ane','Garcia','Castellano','ane_premium','124','1995-05-10','2026-05-05','PREMIUM','2026-11-05'),(3,'Mikel','Lopez','Castellano','mikel_premium','125','1998-03-15','2026-05-05','PREMIUM','2028-05-05'),(4,'Nerea','Sanchez','Euskera','nerea_premium','126','1997-07-22','2026-05-05','PREMIUM','2026-08-05'),(5,'Iker','Fernandez','Castellano','iker_premium','127','1999-12-01','2026-05-05','PREMIUM','2027-05-05'),(6,'Jon','Gomez','Castellano','jon_free','128','2002-07-20','2026-05-05','FREE',NULL),(7,'Maider','Aguirre','Euskera','maider_free','129','2003-11-30','2026-05-05','FREE',NULL),(8,'Ander','Martinez','Castellano','ander_free','1234','2001-09-25','2026-05-05','FREE',NULL),(9,'Leire','Fernandez','Euskera','leire_free','1210','2004-01-05','2026-05-05','FREE',NULL),(10,'Unai','Rodriguez','Castellano','unai_free','1211','2002-04-18','2026-05-05','FREE',NULL),(11,'Admin','Sistema','Castellano','admin','admin123','1990-01-01','2026-05-05','ADMIN',NULL),(12,'Super','Admin','Castellano','superadmin','admin124','1985-06-15','2026-05-05','ADMIN',NULL),(13,'Koldo','Lopez','Español','koldo','123','2000-05-10','2026-05-06','PREMIUM','2027-05-08'),(14,'Mohammed','Aouragh','Euskara','Mohammed','123','1982-10-10','2026-05-18','FREE',NULL),(15,'Hajar','Nassit','English','Hajar','123','2004-01-01','2026-05-18','PREMIUM','2027-05-18'),(16,'m','m','Euskara','m','m','2000-10-11','2026-05-19','PREMIUM','2027-05-19');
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
CREATE DEFINER=`root`@`localhost` PROCEDURE `insertar_artista`(
    p_nombre      VARCHAR(255),
    p_imagen      VARCHAR(255),
    p_genero      VARCHAR(100),
    p_anio_inicio INT,
    p_descripcion TEXT,
    p_tipo        VARCHAR(20),
    p_tipo_musico VARCHAR(20)
)
BEGIN
    INSERT INTO artista (nombre, imagen, genero, anio_inicio, descripcion, tipo, tipo_musico)
    VALUES (p_nombre, p_imagen, p_genero, p_anio_inicio, p_descripcion, p_tipo, p_tipo_musico);
END ;;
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
CREATE DEFINER=`root`@`localhost` PROCEDURE `modificar_artista`(
    p_id_artista  INT,
    p_nombre      VARCHAR(255),
    p_imagen      VARCHAR(255),
    p_genero      VARCHAR(100),
    p_anio_inicio INT,
    p_descripcion TEXT,
    p_tipo_musico VARCHAR(20)
)
BEGIN
    UPDATE artista
    SET nombre      = p_nombre,
        imagen      = p_imagen,
        genero      = p_genero,
        anio_inicio = p_anio_inicio,
        descripcion = p_descripcion,
        tipo_musico = p_tipo_musico
    WHERE id_artista = p_id_artista;
END ;;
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

-- Dump completed on 2026-05-19 16:11:42
