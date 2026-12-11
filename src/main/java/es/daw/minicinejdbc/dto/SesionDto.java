package es.daw.minicinejdbc.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Datos de la sesión entre la vista y el controlador.
 *
 * - No lleva id: el id de la sesión no se publica nunca.
 * - edicion: false = alta, true = edición. Viaja oculto en el formulario.
 * - salaId: lo que envía el select.
 * - salaNombre y salaAforo: solo para mostrar en el listado.
 */
@Data
@NoArgsConstructor
public class SesionDto {

    // Con @NotNull + @Pattern, un campo vacío da un único error.
    // Con @NotBlank + @Pattern saldrían dos errores a la vez.
    @NotNull(message = "El código debe tener el formato SES-0000")
    @Pattern(regexp = "SES-\\d{4}", message = "El código debe tener el formato SES-0000")
    private String codigo;

    private boolean edicion;

    @NotBlank(message = "La película es obligatoria")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String pelicula;

    @NotNull(message = "Selecciona una sala")
    private Integer salaId;

    private String salaNombre;

    private Integer salaAforo;

    // El navegador envía la fecha como 2026-12-10.
    // @DateTimeFormat le indica a Spring ese formato, tanto al recibir el dato
    // como al escribirlo en el <input type="date"> al editar.
    @NotNull(message = "La fecha es obligatoria")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha;

    @Min(value=0, message = "no puede entroducir un valor negativo")
    private Integer vendidas;
}
