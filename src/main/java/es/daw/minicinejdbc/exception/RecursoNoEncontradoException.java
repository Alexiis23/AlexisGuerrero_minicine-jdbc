package es.daw.minicinejdbc.exception;

/** Se pide una sesión o una sala que no existe. */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
