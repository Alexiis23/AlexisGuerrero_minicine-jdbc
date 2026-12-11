package es.daw.minicinejdbc.mapper;

import es.daw.minicinejdbc.dto.SesionDto;
import es.daw.minicinejdbc.model.Sala;
import es.daw.minicinejdbc.model.Sesion;
import org.springframework.stereotype.Component;

/** Convierte entre SesionDto y Sesion. Solo convierte: no usa servicios ni repositorios. */
@Component
public class SesionMapper {

    /** Una sesión que viene de la BD ya existe: si se abre su formulario, es una edición. */
    public SesionDto toDto(Sesion sesion) {
        SesionDto dto = new SesionDto();
        dto.setCodigo(sesion.getCodigo());
        dto.setEdicion(true);
        dto.setPelicula(sesion.getPelicula());
        dto.setSalaId(sesion.getSala().getId());
        dto.setSalaNombre(sesion.getSala().getNombre());
        dto.setSalaAforo(sesion.getSala().getAforo());
        dto.setFecha(sesion.getFecha());
        dto.setVendidas(sesion.getVendidas());
        return dto;
    }

    /**
     * La Sesion resultante no está completa:
     * - id es null, porque el DTO no lo lleva.
     * - La sala solo lleva su id.
     * SesionService se encarga de completarla.
     */
    public Sesion toModelEntity(SesionDto dto) {
        Sala sala = new Sala(dto.getSalaId(), null, null);
        return new Sesion(null, dto.getCodigo(), dto.getPelicula(), sala, dto.getFecha(), dto.getVendidas());
    }
}
