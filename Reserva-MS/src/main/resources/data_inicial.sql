--
-- Script de Inserción de Datos para las Tablas 'reservas' y 'Reserva_asientoIds'
--

-- Se usa la fecha actual para 'fechaCreacion'
SET @CURRENT_DATETIME = NOW();
SET @FUTURE_DATE_1 = DATE_ADD(NOW(), INTERVAL 30 DAY);
SET @FUTURE_DATE_2 = DATE_ADD(NOW(), INTERVAL 60 DAY);
SET @FUTURE_DATE_3 = DATE_ADD(NOW(), INTERVAL 90 DAY);


-- =================================================================
-- 10 REGISTROS PARA LA TABLA 'reservas'
-- Los valores de 'estado' deben ser: 'CANCELLED','CONFIRMED','FAILED','PENDING'
-- =================================================================

INSERT INTO reservas (reservaCode, apellidos, destino, estado, fechaCreacion, fechaViaje, nombre, sagaId, totalMonto, usuarioId) VALUES
(1001, 'Gómez', 'ASTUN', 'CONFIRMED', @CURRENT_DATETIME, @FUTURE_DATE_1, 'Carlos', UUID(), 250.75, 'user001'),
(1002, 'López', 'MONGIE', 'PENDING', @CURRENT_DATETIME, @FUTURE_DATE_2, 'Ana', UUID(), 580.00, 'user002'),
(1003, 'Ramirez', 'ALTO CAMPOO', 'CONFIRMED', @CURRENT_DATETIME, @FUTURE_DATE_1, 'Miguel', UUID(), 120.50, 'user003'),
(1004, 'Flores', 'SIERRA NEVADA', 'PENDING', @CURRENT_DATETIME, @FUTURE_DATE_3, 'Elena', UUID(), 950.99, 'user001'),
(1005, 'Díaz', 'ANDORRA', 'CONFIRMED', @CURRENT_DATETIME, @FUTURE_DATE_1, 'Javier', UUID(), 85.00, 'user004'),
(1006, 'Perez', 'ALPES', 'FAILED', @CURRENT_DATETIME, @FUTURE_DATE_2, 'Sofia', UUID(), 450.00, 'user005'),
(1007, 'Santos', 'CANDANCHU', 'CONFIRMED', @CURRENT_DATETIME, @FUTURE_DATE_3, 'Juan', UUID(), 300.25, 'user003'),
(1008, 'Martínez', 'FORMIGAL', 'PENDING', @CURRENT_DATETIME, @FUTURE_DATE_1, 'Laura', UUID(), 180.00, 'user006'),
(1009, 'Herrera', 'PANTICOSA', 'CANCELLED', @CURRENT_DATETIME, @FUTURE_DATE_2, 'Pedro', UUID(), 620.50, 'user007'),
(1010, 'Castro', 'VALDESQUI', 'CONFIRMED', @CURRENT_DATETIME, @FUTURE_DATE_3, 'María', UUID(), 340.00, 'user004');


-- =================================================================
-- REGISTROS PARA LA TABLA DE MAPEO 'Reserva_asientoIds'
-- Asocia IDs de asiento a las reservas creadas (1001 a 1010)
-- =================================================================

-- Reserva 1001: 2 asientos
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1001, 'A12'),
(1001, 'A13');

-- Reserva 1002: 3 asientos
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1002, 'B05'),
(1002, 'B06'),
(1002, 'B07');

-- Reserva 1003: 1 asiento
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1003, 'C01');

-- Reserva 1004: 4 asientos
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1004, 'D10'),
(1004, 'D11'),
(1004, 'D12'),
(1004, 'D13');

-- Reserva 1005: 1 asiento
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1005, 'E04');

-- Reserva 1006: 2 asientos
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1006, 'F09'),
(1006, 'F10');

-- Reserva 1007: 1 asiento
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1007, 'G02');

-- Reserva 1008: 3 asientos
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1008, 'H15'),
(1008, 'H16'),
(1008, 'H17');

-- Reserva 1009: 1 asiento
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1009, 'I03');

-- Reserva 1010: 2 asientos
INSERT INTO Reserva_asientoIds (Reserva_reservaCode, asientoIds) VALUES
(1010, 'J20'),
(1010, 'J21');