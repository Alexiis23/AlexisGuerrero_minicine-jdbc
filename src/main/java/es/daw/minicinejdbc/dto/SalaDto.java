package es.daw.minicinejdbc.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Datos de la sala entre la vista y el controlador.
 * El id viaja porque la sala no tiene clave de negocio: lo necesitan las URL
 * de edición y borrado y el value del select. Nunca se muestra como dato.
 */
@Data
@NoArgsConstructor
public class SalaDto {

    private Integer id;      // null = alta, con valor = edición

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "Máximo 50 caracteres")
    private String nombre;

    @NotNull(message = "El aforo es obligatorio")
    @Min(value = 1, message = "Debe estar entre 1 y 500")
    @Max(value = 500, message = "Debe estar entre 1 y 500")
    private Integer aforo;
}
