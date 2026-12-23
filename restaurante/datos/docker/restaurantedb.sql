-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: restaurantedb
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `clientes`
--

DROP TABLE IF EXISTS `clientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clientes` (
  `id` int NOT NULL,
  `nombres` varchar(100) NOT NULL,
  `apellidos` varchar(100) NOT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  `correo` varchar(120) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clientes`
--

LOCK TABLES `clientes` WRITE;
/*!40000 ALTER TABLE `clientes` DISABLE KEYS */;
INSERT INTO `clientes` VALUES (1,'Daniel Alejandro','Perez Molina','0998765432','daniel.perez@example.com'),(2,'Valentina Sofia','Gomez Rivera','0981234567','valentina.gomez@example.com'),(3,'Mateo Sebastian','Torres Castillo','0978877665','mateo.torres@example.com'),(4,'Camila Isabel','Vargas Leon','0967788990','camila.vargas@example.com'),(5,'Sebastian Emilio','Navarro Cordero','0954433221','sebastian.navarro@example.com'),(101,'Andrs','Salazar','0998111201','andres.salazar@correo.ec'),(102,'Sofa','Rivadeneira','0987222302','sofia.riva@correo.ec'),(103,'Joaqun','Cevallos','0976333403','j.cevallos@correo.ec'),(104,'Daniela','Pazmio','0965444504','dpazmino@correo.ec'),(105,'Esteban','Ypez','0954555605','eyepez@correo.ec');
/*!40000 ALTER TABLE `clientes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cocinas`
--

DROP TABLE IF EXISTS `cocinas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cocinas` (
  `id` int NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `estado` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cocinas`
--

LOCK TABLES `cocinas` WRITE;
/*!40000 ALTER TABLE `cocinas` DISABLE KEYS */;
INSERT INTO `cocinas` VALUES (1,'Cocina Principal','Preparacion de platos fuertes, guisos y sopas.','activa'),(2,'Estacion de Bebidas','Preparacion de jugos naturales, batidos y refrescos.','activa'),(3,'Area de Parrilla','Preparacion de carnes asadas, chorizos y guarniciones a la plancha.','activa'),(4,'Reposteria y Postres','Emplatado y preparacion de postres frios y horneados.','activa'),(5,'Cocina Fria y Entradas','Preparacion de ensaladas, ceviches y entradas frias.','activa'),(101,'Cocina Caliente','Parrilla, plancha y arroces','ACTIVA'),(102,'Cocina Fra','Ceviches, entradas y ensaladas','ACTIVA'),(103,'Bar','Coctelera, jugos y bebidas','ACTIVA'),(104,'Repostera','Postres y caf','ACTIVA'),(105,'Cocina Auxiliar','Apoyo para eventos','MANTENIMIENTO');
/*!40000 ALTER TABLE `cocinas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `comandas`
--

DROP TABLE IF EXISTS `comandas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `comandas` (
  `id` int NOT NULL,
  `pedidoId` int NOT NULL,
  `cocinaId` int NOT NULL,
  `fechaHora` datetime NOT NULL,
  `estado` varchar(30) DEFAULT NULL,
  `observacion` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `pedidoId` (`pedidoId`),
  KEY `cocinaId` (`cocinaId`),
  CONSTRAINT `comandas_ibfk_1` FOREIGN KEY (`pedidoId`) REFERENCES `pedidos` (`id`),
  CONSTRAINT `comandas_ibfk_2` FOREIGN KEY (`cocinaId`) REFERENCES `cocinas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `comandas`
--

LOCK TABLES `comandas` WRITE;
/*!40000 ALTER TABLE `comandas` DISABLE KEYS */;
INSERT INTO `comandas` VALUES (1,1,1,'2026-12-09 12:32:00','en_preparacion','Servir el seco sin picante.'),(2,2,1,'2026-12-09 12:47:00','pendiente','Encebollado con porcion extra de chifle.'),(3,3,3,'2026-12-09 13:02:00','lista','Chorizo bien dorado.'),(4,4,2,'2026-12-09 13:16:00','entregada','Jugos con poco hielo.'),(5,5,4,'2026-12-09 13:32:00','en_preparacion','Postres para servir al final.'),(101,101,102,'2026-12-21 12:16:00','en_proceso','Poco aj'),(102,102,101,'2026-12-21 12:26:00','lista','Trmino medio'),(103,103,101,'2026-12-21 12:36:00','pendiente','Sin cebolla'),(104,104,103,'2026-12-21 12:41:00','en_proceso','Sin azcar'),(105,105,104,'2026-12-21 12:52:00','entregada','Vela de cumpleaos');
/*!40000 ALTER TABLE `comandas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detallesComanda`
--

DROP TABLE IF EXISTS `detallesComanda`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detallesComanda` (
  `id` int NOT NULL,
  `comandaId` int NOT NULL,
  `productoId` int NOT NULL,
  `cantidad` int NOT NULL,
  `nota` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `comandaId` (`comandaId`),
  KEY `productoId` (`productoId`),
  CONSTRAINT `detallesComanda_ibfk_1` FOREIGN KEY (`comandaId`) REFERENCES `comandas` (`id`),
  CONSTRAINT `detallesComanda_ibfk_2` FOREIGN KEY (`productoId`) REFERENCES `productos` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detallesComanda`
--

LOCK TABLES `detallesComanda` WRITE;
/*!40000 ALTER TABLE `detallesComanda` DISABLE KEYS */;
INSERT INTO `detallesComanda` VALUES (1,1,1,2,'Sin aji ni picante.'),(2,2,2,3,'Con bastante cebolla curtida.'),(3,3,3,2,'Huevo termino medio.'),(4,4,4,4,'Bajos en azucar.'),(5,5,5,2,'Con caramelo extra.'),(101,101,101,2,'Extra chifle'),(102,102,102,1,'Bien cocido'),(103,103,103,3,'Maduro aparte'),(104,104,104,2,'Con bastante hielo'),(105,105,105,1,'Plato frio');
/*!40000 ALTER TABLE `detallesComanda` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `empleados`
--

DROP TABLE IF EXISTS `empleados`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `empleados` (
  `id` int NOT NULL,
  `nombres` varchar(100) NOT NULL,
  `apellidos` varchar(100) NOT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  `cargo` varchar(50) DEFAULT NULL,
  `usuario` varchar(50) DEFAULT NULL,
  `estado` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `empleados`
--

LOCK TABLES `empleados` WRITE;
/*!40000 ALTER TABLE `empleados` DISABLE KEYS */;
INSERT INTO `empleados` VALUES (1,'Carlos Alberto','Mendoza Ruiz','0991234567','Mesero','cmendoza','activo'),(2,'Maria Fernanda','Lopez Torres','0987654321','Mesera','mlopez','activo'),(3,'Andres Felipe','Ramirez Soto','0971122334','Administrador','aramirez','activo'),(4,'Jorge Luis','Castro Vega','0965544332','Cocinero','jcastro','activo'),(5,'Lucia Gabriela','Ortiz Paredes','0959988776','Anfitriona','lortiz','activo'),(101,'Mateo','Andrade','0991102201','Mesero','mandrade','ACTIVO'),(102,'Valeria','Cedeo','0982203302','Chef','vcedeno','ACTIVO'),(103,'Sebastin','Paredes','0973304403','Cajero','sparedes','ACTIVO'),(104,'Camila','Noboa','0964405504','Host','cnoboa','ACTIVO'),(105,'Diego','Viteri','0955506605','Bartender','dviteri','INACTIVO');
/*!40000 ALTER TABLE `empleados` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mesas`
--

DROP TABLE IF EXISTS `mesas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mesas` (
  `id` int NOT NULL,
  `numero` int NOT NULL,
  `capacidad` int NOT NULL,
  `ubicacion` varchar(100) DEFAULT NULL,
  `estado` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mesas`
--

LOCK TABLES `mesas` WRITE;
/*!40000 ALTER TABLE `mesas` DISABLE KEYS */;
INSERT INTO `mesas` VALUES (1,1,2,'Ventana principal','disponible'),(2,2,4,'Salon central','ocupada'),(3,3,4,'Salon central','reservada'),(4,4,6,'Terraza','ocupada'),(5,5,8,'Salon privado','disponible'),(101,11,2,'Terraza','DISPONIBLE'),(102,12,4,'Saln principal','DISPONIBLE'),(103,13,6,'VIP','RESERVADA'),(104,14,4,'Barra','OCUPADA'),(105,15,8,'Patio','DISPONIBLE');
/*!40000 ALTER TABLE `mesas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pedidos`
--

DROP TABLE IF EXISTS `pedidos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pedidos` (
  `id` int NOT NULL,
  `clienteId` int NOT NULL,
  `empleadoId` int NOT NULL,
  `mesaId` int NOT NULL,
  `fechaHora` datetime NOT NULL,
  `estado` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `clienteId` (`clienteId`),
  KEY `empleadoId` (`empleadoId`),
  KEY `mesaId` (`mesaId`),
  CONSTRAINT `pedidos_ibfk_1` FOREIGN KEY (`clienteId`) REFERENCES `clientes` (`id`),
  CONSTRAINT `pedidos_ibfk_2` FOREIGN KEY (`empleadoId`) REFERENCES `empleados` (`id`),
  CONSTRAINT `pedidos_ibfk_3` FOREIGN KEY (`mesaId`) REFERENCES `mesas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pedidos`
--

LOCK TABLES `pedidos` WRITE;
/*!40000 ALTER TABLE `pedidos` DISABLE KEYS */;
INSERT INTO `pedidos` VALUES (1,1,1,2,'2026-12-09 12:30:00','en_preparacion'),(2,2,2,1,'2026-12-09 12:45:00','registrado'),(3,3,1,4,'2026-12-09 13:00:00','listo'),(4,4,2,3,'2026-12-09 13:15:00','entregado'),(5,5,1,5,'2026-12-09 13:30:00','en_preparacion'),(101,101,101,101,'2026-12-21 12:15:00','en_preparacion'),(102,102,101,102,'2026-12-21 12:25:00','entregado'),(103,103,104,103,'2026-12-21 12:35:00','registrado'),(104,104,105,104,'2026-12-21 12:40:00','en_preparacion'),(105,105,101,105,'2026-12-21 12:50:00','listo');
/*!40000 ALTER TABLE `pedidos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `productos`
--

DROP TABLE IF EXISTS `productos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `productos` (
  `id` int NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `categoria` varchar(60) DEFAULT NULL,
  `disponible` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productos`
--

LOCK TABLES `productos` WRITE;
/*!40000 ALTER TABLE `productos` DISABLE KEYS */;
INSERT INTO `productos` VALUES (1,'Seco de Pollo','Pollo guisado acompaado de arroz amarillo, maduro y ensalada.','Plato principal',1),(2,'Encebollado','Sopa tradicional de pescado albacora con yuca y cebolla curtida.','Sopa',1),(3,'Llapingachos','Tortillas de papa acompaadas de huevo frito, chorizo y aguacate.','Plato principal',1),(4,'Jugo de Mora','Bebida natural preparada con mora fresca.','Bebida',1),(5,'Flan de Vainilla','Postre tradicional horneado con bao de caramelo.','Postre',1),(101,'Ceviche de camarn','Con chifle, canguil y curtido','Entrada',1),(102,'Lomo fino a la parrilla','Con papas criollas y ensalada','Plato fuerte',1),(103,'Seco de pollo','Acompaado de arroz y maduro','Plato fuerte',1),(104,'Limonada de hierbabuena','Natural bien fra','Bebida',1),(105,'Tarta de maracuy','Porcin individual de la casa','Postre',0);
/*!40000 ALTER TABLE `productos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reservas`
--

DROP TABLE IF EXISTS `reservas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reservas` (
  `id` int NOT NULL,
  `clienteId` int NOT NULL,
  `mesaId` int NOT NULL,
  `fechaHora` datetime NOT NULL,
  `numPersonas` int NOT NULL,
  `estado` varchar(30) DEFAULT NULL,
  `observacion` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `clienteId` (`clienteId`),
  KEY `mesaId` (`mesaId`),
  CONSTRAINT `reservas_ibfk_1` FOREIGN KEY (`clienteId`) REFERENCES `clientes` (`id`),
  CONSTRAINT `reservas_ibfk_2` FOREIGN KEY (`mesaId`) REFERENCES `mesas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reservas`
--

LOCK TABLES `reservas` WRITE;
/*!40000 ALTER TABLE `reservas` DISABLE KEYS */;
INSERT INTO `reservas` VALUES (1,4,3,'2026-12-09 19:00:00',4,'confirmada','Celebracion de cumpleaos familiar.'),(2,1,5,'2026-12-10 20:00:00',7,'pendiente','Reunion de trabajo, solicitan zona tranquila.'),(3,2,1,'2026-12-11 13:00:00',2,'confirmada','Mesa junto a la ventana.'),(4,3,4,'2026-12-12 14:30:00',5,'confirmada','Almuerzo en terraza.'),(5,5,2,'2026-12-13 19:30:00',4,'pendiente','Requieren silla para bebe.'),(101,101,101,'2026-12-21 13:30:00',2,'confirmada','Mesa junto al borde'),(102,102,102,'2026-12-21 14:00:00',4,'confirmada','Silla para bebe'),(103,103,103,'2026-12-21 19:00:00',6,'pendiente','Cena de aniversario'),(104,104,104,'2026-12-21 19:30:00',3,'cancelada','Reprogramar manana'),(105,105,105,'2026-12-22 13:00:00',8,'confirmada','Almuerzo familiar');
/*!40000 ALTER TABLE `reservas` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-22 12:42:16
