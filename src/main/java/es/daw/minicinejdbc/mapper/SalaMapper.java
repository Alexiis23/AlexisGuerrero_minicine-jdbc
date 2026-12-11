package es.daw.minicinejdbc.mapper;

import es.daw.minicinejdbc.dto.SalaDto;
import es.daw.minicinejdbc.model.Sala;
import org.springframework.stereotype.Component;

/** Convierte entre SalaDto y Sala. Solo convierte: no usa servicios ni repositorios. */
@Component
public class SalaMapper {

    public SalaDto toDto(Sala sala) {
        SalaDto dto = new SalaDto();
        dto.setId(sala.getId());
        dto.setNombre(sala.getNombre());
        dto.setAforo(sala.getAforo());
        return dto;
    }

    public Sala toModelEntity(SalaDto dto) {
        return new Sala(dto.getId(), dto.getNombre(), dto.getAforo());
    }
}
