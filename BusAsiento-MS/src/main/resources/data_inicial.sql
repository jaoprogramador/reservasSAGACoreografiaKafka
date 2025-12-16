-- 1. Reserva 1001 (CONFIRMED -> RESERVADO) | Destino: ASTUN | Asientos: A12, A13
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1001, 'user001', 'ASTUN', CURRENT_TIMESTAMP(), 'A12', 'RESERVADO'),
(1001, 'user001', 'ASTUN', CURRENT_TIMESTAMP(), 'A13', 'RESERVADO');

-- 2. Reserva 1002 (PENDING -> CERRADO) | Destino: MONGIE | Asientos: B05, B06, B07
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1002, 'user002', 'MONGIE', CURRENT_TIMESTAMP(), 'B05', 'CERRADO'),
(1002, 'user002', 'MONGIE', CURRENT_TIMESTAMP(), 'B06', 'CERRADO'),
(1002, 'user002', 'MONGIE', CURRENT_TIMESTAMP(), 'B07', 'CERRADO');

-- 3. Reserva 1003 (CONFIRMED -> RESERVADO) | Destino: ALTO CAMPOO | Asientos: C01
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1003, 'user003', 'ALTO CAMPOO', CURRENT_TIMESTAMP(), 'C01', 'RESERVADO');

-- 4. Reserva 1004 (PENDING -> CERRADO) | Destino: SIERRA NEVADA | Asientos: D10, D11, D12, D13
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1004, 'user001', 'SIERRA NEVADA', CURRENT_TIMESTAMP(), 'D10', 'CERRADO'),
(1004, 'user001', 'SIERRA NEVADA', CURRENT_TIMESTAMP(), 'D11', 'CERRADO'),
(1004, 'user001', 'SIERRA NEVADA', CURRENT_TIMESTAMP(), 'D12', 'CERRADO'),
(1004, 'user001', 'SIERRA NEVADA', CURRENT_TIMESTAMP(), 'D13', 'CERRADO');

-- 5. Reserva 1005 (CONFIRMED -> RESERVADO) | Destino: ANDORRA | Asientos: E04
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1005, 'user004', 'ANDORRA', CURRENT_TIMESTAMP(), 'E04', 'RESERVADO');

-- 6. Reserva 1006 (FAILED -> DISPONIBLE) | Destino: ALPES | Asientos: F09, F10
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1006, 'user005', 'ALPES', CURRENT_TIMESTAMP(), 'F09', 'DISPONIBLE'),
(1006, 'user005', 'ALPES', CURRENT_TIMESTAMP(), 'F10', 'DISPONIBLE');

-- 7. Reserva 1007 (CONFIRMED -> RESERVADO) | Destino: CANDANCHU | Asientos: G02
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1007, 'user003', 'CANDANCHU', CURRENT_TIMESTAMP(), 'G02', 'RESERVADO');

-- 8. Reserva 1008 (PENDING -> CERRADO) | Destino: FORMIGAL | Asientos: H15, H16, H17
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1008, 'user006', 'FORMIGAL', CURRENT_TIMESTAMP(), 'H15', 'CERRADO'),
(1008, 'user006', 'FORMIGAL', CURRENT_TIMESTAMP(), 'H16', 'CERRADO'),
(1008, 'user006', 'FORMIGAL', CURRENT_TIMESTAMP(), 'H17', 'CERRADO');

-- 9. Reserva 1009 (CANCELLED -> DISPONIBLE) | Destino: PANTICOSA | Asientos: I03
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1009, 'user007', 'PANTICOSA', CURRENT_TIMESTAMP(), 'I03', 'DISPONIBLE');

-- 10. Reserva 1010 (CONFIRMED -> RESERVADO) | Destino: VALDESQUI | Asientos: J20, J21
INSERT INTO AsientoBus (reservaId, usuarioId, routeId, reservadoEn, seatNumber, estado)
VALUES
(1010, 'user004', 'VALDESQUI', CURRENT_TIMESTAMP(), 'J20', 'RESERVADO'),
(1010, 'user004', 'VALDESQUI', CURRENT_TIMESTAMP(), 'J21', 'RESERVADO')