package es.daw.minicinejdbc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Fila de la tabla SALA.
 * POJO sin anotaciones: ni de persistencia ni de validación.
 * Las validaciones del formulario están en SalaDto.
 *
 * - aforo: número de butacas de la sala. Cada sala tiene el suyo.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sala {

    private Integer id;
    private String nombre;
    private Integer aforo;
}
