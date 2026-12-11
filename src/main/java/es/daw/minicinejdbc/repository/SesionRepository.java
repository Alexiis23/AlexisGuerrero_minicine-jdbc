package es.daw.minicinejdbc.repository;

import es.daw.minicinejdbc.model.Sesion;

import java.util.Optional;

public interface SesionRepository extends GenericRepository<Sesion, Integer> {

    /** El código es la clave de negocio: el usuario identifica las sesiones por él. */
    Optional<Sesion> findByCodigo(String codigo);

    /** Cuántas sesiones tiene una sala. Lo usa SalaService antes de borrar. */
    int countBySalaId(Integer salaId);

}
