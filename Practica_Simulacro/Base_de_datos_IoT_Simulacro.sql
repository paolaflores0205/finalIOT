CREATE DATABASE IF NOT EXISTS `iot_simulacro` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `iot_simulacro`;

DROP TABLE IF EXISTS `dispositivos`;
DROP TABLE IF EXISTS `zonas`;

CREATE TABLE `zonas` (
  `zona_id` VARCHAR(10) NOT NULL,
  `nombre_zona` VARCHAR(40) NOT NULL,
  `piso` VARCHAR(15) NOT NULL,
  `capacidad_max` INT NOT NULL,
  PRIMARY KEY (`zona_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `zonas` (`zona_id`, `nombre_zona`, `piso`, `capacidad_max`) VALUES
('Z_LAB1', 'Laboratorio Telecomunicaciones', 'Piso 1', 30),
('Z_LAB2', 'Laboratorio Redes IoT', 'Piso 2', 25),
('Z_DATA', 'Centro de Datos', 'Sotano', 50),
('Z_AUDI', 'Auditorio Principal', 'Piso 1', 15),
('Z_AZOT', 'Azotea Antenas', 'Piso 4', 20);

CREATE TABLE `dispositivos` (
  `dispositivo_id` INT NOT NULL,
  `nombre` VARCHAR(40) NOT NULL,
  `tipo` VARCHAR(30) NOT NULL,
  `ip_local` VARCHAR(20) NOT NULL,
  `estado` VARCHAR(15) NOT NULL,
  `zona_id` VARCHAR(10) NOT NULL,
  PRIMARY KEY (`dispositivo_id`),
  CONSTRAINT `fk_disp_zona` FOREIGN KEY (`zona_id`) REFERENCES `zonas` (`zona_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `dispositivos` (`dispositivo_id`, `nombre`, `tipo`, `ip_local`, `estado`, `zona_id`) VALUES
(101, 'SensorTemp_A1', 'Temperatura', '192.168.10.11', 'ACTIVO', 'Z_LAB1'),
(102, 'SensorHum_A2', 'Humedad', '192.168.10.12', 'ACTIVO', 'Z_LAB1'),
(103, 'ActuadorRelay_B1', 'Actuador', '192.168.10.21', 'ACTIVO', 'Z_LAB2'),
(104, 'SensorTemp_B2', 'Temperatura', '192.168.10.22', 'INACTIVO', 'Z_LAB2'),
(105, 'CamaraIP_C1', 'Video', '192.168.10.31', 'ACTIVO', 'Z_DATA'),
(106, 'SensorGas_C2', 'Gas', '192.168.10.32', 'ACTIVO', 'Z_DATA'),
(107, 'BeaconBLE_D1', 'Proximidad', '192.168.10.41', 'ACTIVO', 'Z_AUDI'),
(108, 'Barometro_E1', 'Presion', '192.168.10.51', 'ACTIVO', 'Z_AZOT'),
(109, 'Anemometro_E2', 'Viento', '192.168.10.52', 'ACTIVO', 'Z_AZOT'),
(110, 'SensorLuz_B3', 'Luminosidad', '192.168.10.23', 'ACTIVO', 'Z_LAB2');
