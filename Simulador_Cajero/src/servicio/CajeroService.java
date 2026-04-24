package servicio;

import excepciones.CajeroException;
import excepciones.MontoInvalidoException;
import modelo.Cuenta;

public class CajeroService implements Runnable {
    private Cuenta cuenta;
    private String nombreUsuario;
    private boolean esRetiro;
    private double monto;

    public CajeroService(Cuenta cuenta, String nombreUsuario, boolean esRetiro, double monto) {
        this.cuenta = cuenta;
        this.nombreUsuario = nombreUsuario;
        this.esRetiro = esRetiro;
        this.monto = monto;
    }

    @Override
    public void run() {
        System.out.println("-> " + nombreUsuario + " inició operación en el cajero.");
        
        // Uso coherente de bloques try-catch
        try {
            if (esRetiro) {
                cuenta.retirar(monto);
                System.out.println("<- ÉXITO: " + nombreUsuario + " retiró $" + monto);
            } else {
                cuenta.depositar(monto);
                System.out.println("<- ÉXITO: " + nombreUsuario + " depositó $" + monto);
            }
        } catch (MontoInvalidoException e) {
            // Error de Validación (Técnico / Entrada)
            System.err.println("[VALIDACIÓN] " + nombreUsuario + " - Error: " + e.getMessage());
        } catch (CajeroException e) {
            // Error de Dominio (Reglas de negocio)
            System.err.println("[NEGOCIO] " + nombreUsuario + " - Error: " + e.getMessage());
        } catch (Exception e) {
            // Error técnico general (se evita el uso indiscriminado poniéndolo al final como salvavidas)
            System.err.println("[SISTEMA] Error inesperado: " + e.getMessage());
        }
    }
}