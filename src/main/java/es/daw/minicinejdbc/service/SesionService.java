package es.daw.minicinejdbc.service;

import es.daw.minicinejdbc.exception.CodigoDuplicadoException;
import es.daw.minicinejdbc.exception.RecursoNoEncontradoException;
import es.daw.minicinejdbc.exception.SesionCompletaException;
import es.daw.minicinejdbc.model.Sala;
import es.daw.minicinejdbc.model.Sesion;
import es.daw.minicinejdbc.repository.SalaRepository;
import es.daw.minicinejdbc.repository.SesionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SesionService {

    private final SesionRepository sesionRepository;
    private final SalaRepository salaRepository;


    /** Ordenadas por fecha: el repositorio ya las devuelve así. */
    public List<Sesion> listar(Integer mostrar,
                               String ordenarPor,
                               boolean descendente,
                               boolean soloFinDeSemana) {
        Comparator<Sesion> comparador = "pelicula".equalsIgnoreCase(ordenarPor)
                ? Comparator.comparing(
                        Sesion::getPelicula,
                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER))
                        .thenComparing(
                                Sesion::getFecha,
                                Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparing(
                                Sesion::getCodigo,
                                Comparator.nullsLast(Comparator.naturalOrder()))
                : Comparator.comparing(
                        Sesion::getFecha,
                        Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparing(
                                Sesion::getCodigo,
                                Comparator.nullsLast(Comparator.naturalOrder()));

        if (descendente) {
            comparador = comparador.reversed();
        }

        Comparator<Sesion> comparadorFinal = comparador;
        return sesionRepository.findAll().stream()
                .filter(s -> !soloFinDeSemana
                        || s.getFecha() != null
                        && (s.getFecha().getDayOfWeek() == DayOfWeek.SATURDAY
                        || s.getFecha().getDayOfWeek() == DayOfWeek.SUNDAY))
                .sorted(comparadorFinal)
                .limit(mostrar == null ? Long.MAX_VALUE : Math.max(mostrar, 0))
                .toList();
    }

    public Sesion buscarPorCodigo(String codigo) {
        return sesionRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la sesión con código " + codigo));
    }

    public Sesion crear(Sesion sesion) {
        // Regla de negocio: el código no se puede repetir
        if (sesionRepository.findByCodigo(sesion.getCodigo()).isPresent()) {
            throw new CodigoDuplicadoException(sesion.getCodigo());
        }
        prepararParaGuardar(sesion);
        sesionRepository.save(sesion);
        return sesion;
    }

    /**
     * La sesión llega del mapper sin id, porque el DTO no lo lleva.
     * La localizamos por código para recuperar su id, que es lo que usa el repositorio.
     */
    public Sesion actualizar(Sesion sesion) {
        Sesion existente = buscarPorCodigo(sesion.getCodigo());
        sesion.setId(existente.getId());
        prepararParaGuardar(sesion);
        sesionRepository.update(sesion);
        return sesion;
    }

    public void borrar(String codigo) {
        Sesion sesion = buscarPorCodigo(codigo);
        sesionRepository.delete(sesion.getId());
    }

    // Reglas comunes a crear y actualizar
    private void prepararParaGuardar(Sesion sesion) {
        sesion.setPelicula(sesion.getPelicula().trim());

        // Regla de negocio: la sala tiene que existir
        Integer salaId = sesion.getSala().getId();
        Sala sala = salaRepository.findById(salaId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la sala indicada"));
        sesion.setSala(sala);   // ahora lleva también el nombre y el aforo
    }

    public Sesion vender(String codigo) {
        Sesion sesion = buscarPorCodigo(codigo);

        if (sesion.getVendidas() >= sesion.getSala().getAforo()) {
            throw new SesionCompletaException("No hay entradas disponibles para la sesión: " + sesion.getPelicula());
        }

        sesion.setVendidas(sesion.getVendidas() + 1);
        sesionRepository.update(sesion);
        return sesion;
    }

}
