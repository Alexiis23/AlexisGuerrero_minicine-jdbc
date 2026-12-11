package es.daw.minicinejdbc.exception;

/** Regla de negocio: no puede haber dos sesiones con el mismo código. */
public class CodigoDuplicadoException extends RuntimeException {

    public CodigoDuplicadoException(String codigo) {
        super("Ya existe una sesión con el código " + codigo);
    }
}
