package es.daw.minicinejdbc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Fila de la tabla SESION: un pase de una película en una sala un día concreto.
 *
 * - id: clave técnica. Se usa internamente y no se publica.
 * - codigo: clave de negocio (SES-0001). Es lo que ve el usuario y lo que viaja en las URL.
 * - sala: objeto completo (con nombre y aforo), no el INT de la columna sala_id.
 * - fecha: LocalDate, una fecha sin hora ni zona horaria (tipo DATE de la BD).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sesion {

    private Integer id;
    private String codigo;
    private String pelicula;
    private Sala sala;
    private LocalDate fecha;
    private Integer vendidas;
}
