package es.daw.minicinejdbc.service;

import es.daw.minicinejdbc.exception.RecursoNoEncontradoException;
import es.daw.minicinejdbc.model.Sala;
import es.daw.minicinejdbc.repository.SalaRepository;
import es.daw.minicinejdbc.repository.SesionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaService {

    private final SalaRepository salaRepository;
    private final SesionRepository sesionRepository;


    public List<Sala> listar() {
        return salaRepository.findAll();
    }

    public Sala buscarPorId(Integer id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la sala indicada"));
    }

    public Sala crear(Sala sala) {
        sala.setNombre(sala.getNombre().trim());
        salaRepository.save(sala);
        return sala;
    }

    public Sala actualizar(Sala sala) {
        buscarPorId(sala.getId());
        sala.setNombre(sala.getNombre().trim());
        salaRepository.update(sala);
        return sala;
    }

    /**
     * Borra la sala y devuelve cuántas sesiones tenía.
     * Las sesiones NO se borran aquí: lo hace la BD por el ON DELETE CASCADE.
     * Por eso hay que contarlas antes: después ya no existen.
     */
    public int borrar(Integer id) {
        buscarPorId(id);
        int numSesiones = sesionRepository.countBySalaId(id);
        salaRepository.delete(id);
        return numSesiones;
    }
}
