package excepciones;

public class CuentaBloqueadaException extends CajeroException {
    public CuentaBloqueadaException(String mensaje) {
        super(mensaje);
    }
}