package es.daw.minicinejdbc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Fila del informe de taquilla: resultado de una consulta, no una entidad. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaquillaPeliculaDto {

    private String pelicula;
    private int numSesiones;
    private int entradas;
    private double ocupacion;   // porcentaje con un decimal: 87.5
}
