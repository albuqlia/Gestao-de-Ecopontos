CREATE DATABASE  IF NOT EXISTS `ecoponto_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci */;
USE `ecoponto_db`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: ecoponto_db
-- ------------------------------------------------------
-- Server version	5.5.5-10.4.32-MariaDB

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
-- Table structure for table `ecoponto`
--

DROP TABLE IF EXISTS `ecoponto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ecoponto` (
  `id_ecoponto` int(11) NOT NULL AUTO_INCREMENT,
  `nome_ecoponto` varchar(80) NOT NULL,
  `bairro` varchar(50) NOT NULL,
  `endereco` varchar(120) NOT NULL,
  `tipo_residuo` varchar(60) NOT NULL,
  `capacidade_maxima` decimal(8,2) NOT NULL,
  `horario_funcionamento` varchar(50) NOT NULL,
  `status` varchar(15) NOT NULL DEFAULT 'Ativo',
  `ativo` tinyint(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id_ecoponto`),
  UNIQUE KEY `uq_ecoponto_nome` (`nome_ecoponto`),
  CONSTRAINT `ck_ecoponto_capacidade` CHECK (`capacidade_maxima` > 0),
  CONSTRAINT `ck_ecoponto_status` CHECK (`status` in ('Ativo','Lotado'))
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ecoponto`
--

LOCK TABLES `ecoponto` WRITE;
/*!40000 ALTER TABLE `ecoponto` DISABLE KEYS */;
INSERT INTO `ecoponto` VALUES (6,'Ecoponto Central','Centro','Av. Rio Branco, 500','Plástico, Papel, Metal, Vidro',5000.00,'08:00 - 18:00','Ativo',1),(7,'Ecoponto Vila Mariana','Vila Mariana','Rua Domingos de Morais, 1200','Eletrônicos, Baterias, Óleo de Cozinha',2500.00,'08:00 - 17:00','Ativo',1),(8,'Ecoponto Pinheiros','Pinheiros','Rua Teodoro Sampaio, 850','Entulho de Obras, Madeira, Podas',8000.00,'07:00 - 19:00','Lotado',1),(9,'Ecoponto Tatuapé','Tatuapé','Rua Tuiuti, 2100','Plástico, Papel, Vidro, Metal',4000.00,'08:00 - 17:00','Lotado',1),(10,'Ecoponto Moema','Moema','Av. Ibirapuera, 3000','Eletrônicos, Lâmpadas, Pilhas',1500.00,'09:00 - 16:00','Ativo',1),(12,'Ecoponto CT','Cidade Tiradentes','Avenida dos Têxteis, 2400','Entulho, madeira e poda',1500.00,'06:00 - 22:00','Lotado',0);
/*!40000 ALTER TABLE `ecoponto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `registro_coleta`
--

DROP TABLE IF EXISTS `registro_coleta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `registro_coleta` (
  `id_coleta` int(11) NOT NULL AUTO_INCREMENT,
  `nome_motorista` varchar(80) NOT NULL,
  `cpf` char(11) NOT NULL,
  `telefone` varchar(15) NOT NULL,
  `material` varchar(100) NOT NULL,
  `peso` decimal(8,2) NOT NULL,
  `data_coleta` date NOT NULL,
  `id_ecoponto` int(11) NOT NULL,
  PRIMARY KEY (`id_coleta`),
  KEY `fk_coleta_ecoponto` (`id_ecoponto`),
  CONSTRAINT `fk_coleta_ecoponto` FOREIGN KEY (`id_ecoponto`) REFERENCES `ecoponto` (`id_ecoponto`) ON UPDATE CASCADE,
  CONSTRAINT `ck_coleta_peso` CHECK (`peso` > 0)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `registro_coleta`
--

LOCK TABLES `registro_coleta` WRITE;
/*!40000 ALTER TABLE `registro_coleta` DISABLE KEYS */;
INSERT INTO `registro_coleta` VALUES (4,'Julia','24026805808','11916105819','Plástico',1000.00,'2026-11-27',6),(5,'Roberto','12345678908','11958201019','Vidro',1000.00,'2026-11-27',12);
/*!40000 ALTER TABLE `registro_coleta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` int(11) NOT NULL AUTO_INCREMENT,
  `login` varchar(50) NOT NULL,
  `senha` varchar(255) NOT NULL,
  `nome_usuario` varchar(80) NOT NULL,
  `perfil` varchar(20) NOT NULL,
  `ativo` tinyint(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `uq_usuario_login` (`login`),
  CONSTRAINT `ck_usuario_perfil` CHECK (`perfil` in ('GESTOR','OPERADOR'))
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'admin','123456','Administrador do Sistema','GESTOR',1),(2,'operador','123456','Operador de Coletas','OPERADOR',1);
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

-- Dump completed on 2026-11-27  8:34:07
