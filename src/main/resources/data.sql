-- Salas: cada una con su aforo. La Sala 6 no tiene sesiones (es el caso 0..N)
INSERT INTO sala (nombre, aforo) VALUES ('Sala 1', 120);  -- 1
INSERT INTO sala (nombre, aforo) VALUES ('Sala 2', 80);   -- 2
INSERT INTO sala (nombre, aforo) VALUES ('Sala 3', 60);   -- 3
INSERT INTO sala (nombre, aforo) VALUES ('Sala 4', 40);   -- 4
INSERT INTO sala (nombre, aforo) VALUES ('Sala VIP', 20); -- 5
INSERT INTO sala (nombre, aforo) VALUES ('Sala 6', 100);  -- 6

-- Sesiones de diciembre de 2026, con sus entradas vendidas. Los títulos de las películas son reales.
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0001', 'El laberinto del fauno', 1, '2026-12-04', 96);  -- vie
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0002', 'Campeones', 2, '2026-12-04', 80);  -- vie
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0003', 'Mar adentro', 3, '2026-12-05', 42);  -- sáb
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0004', 'La sociedad de la nieve', 1, '2026-12-05', 120);  -- sáb
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0005', 'Volver', 4, '2026-12-05', 18);  -- sáb
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0006', 'Alcarràs', 5, '2026-12-06', 20);  -- dom
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0007', 'El laberinto del fauno', 2, '2026-12-06', 64);  -- dom
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0008', 'Todo sobre mi madre', 3, '2026-12-07', 15);  -- lun
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0009', 'Abre los ojos', 4, '2026-12-08', 0);  -- mar
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0010', 'As bestas', 2, '2026-12-09', 33);  -- mié
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0011', 'Campeones', 1, '2026-12-10', 75);  -- jue
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0012', 'Volver', 3, '2026-12-11', 27);  -- vie
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0013', 'La sociedad de la nieve', 2, '2026-12-12', 79);  -- sáb
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0014', 'Mar adentro', 5, '2026-12-12', 20);  -- sáb
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0015', 'El espíritu de la colmena', 4, '2026-12-13', 12);  -- dom
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0016', 'Alcarràs', 3, '2026-12-13', 38);  -- dom
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0017', 'Todo sobre mi madre', 1, '2026-12-15', 0);  -- mar
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0018', 'As bestas', 4, '2026-12-16', 40);  -- mié
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0019', 'Campeones', 5, '2026-12-18', 10);  -- vie
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0020', 'El laberinto del fauno', 3, '2026-12-19', 0);  -- sáb
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0021', 'Abre los ojos', 2, '2026-12-20', 0);  -- dom
INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas) VALUES ('SES-0022', 'El espíritu de la colmena', 1, '2026-12-20', 31);  -- dom
