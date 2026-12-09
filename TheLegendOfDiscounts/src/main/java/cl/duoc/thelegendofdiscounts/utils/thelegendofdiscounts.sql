-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 09-12-2026 a las 19:14:14
-- Versión del servidor: 10.11.16-MariaDB
-- Versión de PHP: 8.3.36

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `thelegendofdiscounts`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `proveedor`
--

CREATE TABLE `proveedor` (
  `id_proveedor` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `correo` varchar(100) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `tipo` varchar(20) NOT NULL,
  `activo` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `proveedor`
--

INSERT INTO `proveedor` (`id_proveedor`, `nombre`, `correo`, `telefono`, `tipo`, `activo`) VALUES
(1, 'Pixel Games', 'pixel@example.com', '912345678', 'Nacional', 1),
(2, 'Global Gaming', 'global@example.com', '987654321', 'Internacional', 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `videojuego`
--

CREATE TABLE `videojuego` (
  `codigo` varchar(8) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  `clasificacion` varchar(10) NOT NULL,
  `genero` varchar(50) NOT NULL,
  `plataforma` varchar(50) NOT NULL,
  `estado` varchar(20) NOT NULL,
  `fecha_lanzamiento` date NOT NULL,
  `tiene_dlc` tinyint(1) NOT NULL,
  `id_proveedor` int(11) NOT NULL,
  `tipo` varchar(20) NOT NULL,
  `modalidad` varchar(20) DEFAULT NULL,
  `cantidad_jugadores` int(11) DEFAULT NULL,
  `horas_juego` int(11) DEFAULT NULL,
  `tipo_campana` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `videojuego`
--

INSERT INTO `videojuego` (`codigo`, `nombre`, `precio`, `clasificacion`, `genero`, `plataforma`, `estado`, `fecha_lanzamiento`, `tiene_dlc`, `id_proveedor`, `tipo`, `modalidad`, `cantidad_jugadores`, `horas_juego`, `tipo_campana`) VALUES
('VG-00001', 'Mario Kart 8 Deluxe', 20000.00, 'E', 'Carreras', 'Nintendo Switch', 'Pendiente', '2017-04-28', 1, 1, 'MULTIJUGADOR', 'Online', 8, NULL, NULL),
('VG-00002', 'Skyrim', 20000.00, 'M', 'RPG', 'PC', 'Pendiente', '2011-11-11', 1, 2, 'INDIVIDUAL', NULL, NULL, 30, 'No Lineal'),
('VG-00003', 'Rayman Legends', 15000.00, 'E10+', 'Plataformas', 'Nintendo Switch', 'Pendiente', '2017-09-12', 0, 1, 'MULTIJUGADOR', 'Presencial', 4, NULL, NULL),
('VG-00004', 'Resident Evil 2 Remake', 25000.00, 'M', 'Survival Horror', 'PC', 'Pendiente', '2019-01-25', 1, 2, 'INDIVIDUAL', NULL, NULL, 15, 'Lineal');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  ADD PRIMARY KEY (`id_proveedor`);

--
-- Indices de la tabla `videojuego`
--
ALTER TABLE `videojuego`
  ADD PRIMARY KEY (`codigo`),
  ADD KEY `id_proveedor` (`id_proveedor`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  MODIFY `id_proveedor` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `videojuego`
--
ALTER TABLE `videojuego`
  ADD CONSTRAINT `videojuego_ibfk_1` FOREIGN KEY (`id_proveedor`) REFERENCES `proveedor` (`id_proveedor`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
