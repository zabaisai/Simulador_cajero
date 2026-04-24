package excepciones;

public class FondosInsuficientesException extends CajeroException {
    public FondosInsuficientesException(String mensaje) {
        super(mensaje);
    }
}