package es.daw.minicinejdbc.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Data
@NoArgsConstructor
public class FiltrosDto {

    @Min(value = 1, message = "Debe mostrar al menos 1 sesión")
    @Max(value = 1000, message = "Máximo 1000 sesiones")
    Integer mostrar;

    String ordenarPor;

    boolean descendente;

    boolean soloFinDeSemana;

}
