-- Se borran en orden inverso a las dependencias (primero la tabla "hija")
DROP TABLE IF EXISTS sesion;
DROP TABLE IF EXISTS sala;

-- Tabla "padre": lado 1 de la relación
-- Cada sala tiene su propio aforo (número de butacas)
CREATE TABLE sala (
                      id     INT          AUTO_INCREMENT PRIMARY KEY,
                      nombre VARCHAR(50)  NOT NULL,
                      aforo  INT          NOT NULL
);

-- Tabla "hija": lado N de la relación (cada sesión se proyecta en UNA sala)
CREATE TABLE sesion (
                        id       INT          AUTO_INCREMENT PRIMARY KEY,  -- clave técnica: no se publica
                        codigo   VARCHAR(8)   NOT NULL,                    -- clave de negocio: SES-0001
                        pelicula VARCHAR(100) NOT NULL,
                        sala_id  INT          NOT NULL,
                        fecha    DATE         NOT NULL,
                        vendidas INT          NOT NULL DEFAULT 0,
                        CONSTRAINT uq_sesion_codigo UNIQUE (codigo),
    -- ON DELETE CASCADE: al borrar una sala, la BD borra también sus sesiones.
    -- Sin esta cláusula, el DELETE de una sala con sesiones daría un error de integridad.
                        CONSTRAINT fk_sesion_sala
                            FOREIGN KEY (sala_id) REFERENCES sala (id) ON DELETE CASCADE
);
