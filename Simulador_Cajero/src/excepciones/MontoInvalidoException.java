package excepciones;

// Es RuntimeException porque es un error de validación técnica de los datos de entrada
public class MontoInvalidoException extends RuntimeException {
    public MontoInvalidoException(String mensaje) {
        super(mensaje);
    }
}