
package modelo;
import excepciones.CajeroException;
import excepciones.CuentaBloqueadaException;
import excepciones.FondosInsuficientesException;
import excepciones.MontoInvalidoException;
import servicio.LoggerAsincrono;

public class Cuenta {
    private double saldo;
    private boolean bloqueada;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
        this.bloqueada = false;
    }

    public boolean isBloqueada() { return bloqueada; }
    public void setBloqueada(boolean bloqueada) { this.bloqueada = bloqueada; }

    public synchronized double consultarSaldo() {
        return saldo;
    }

    /* * NOTA SOBRE CONCURRENCIA:
     * Para evidenciar el problema de concurrencia (condición de carrera) en tu versión inicial,
     * simplemente borra la palabra 'synchronized' de este método y ejecuta el Main.
     * Verás que dos usuarios pueden retirar dinero al mismo tiempo superando el límite.
     */
    public synchronized void retirar(double monto) throws CajeroException {
        // 1. Validaciones
        if (bloqueada) throw new CuentaBloqueadaException("La cuenta se encuentra bloqueada.");
        if (monto <= 0) throw new MontoInvalidoException("El monto a retirar debe ser mayor a cero.");
        if (monto > saldo) throw new FondosInsuficientesException("Fondos insuficientes. Saldo actual: $" + saldo);

        // Simulamos un retraso para provocar la condición de carrera si no existiera el "synchronized"
        try {
            Thread.sleep(200); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 2. Operación
        saldo -= monto;
        
        // 3. Asincronía
        LoggerAsincrono.registrarOperacion("Retiro exitoso de $" + monto + ". Nuevo saldo: $" + saldo);
    }

    public synchronized void depositar(double monto) throws CajeroException {
        if (bloqueada) throw new CuentaBloqueadaException("La cuenta se encuentra bloqueada.");
        if (monto <= 0) throw new MontoInvalidoException("El monto a depositar debe ser mayor a cero.");

        saldo += monto;
        LoggerAsincrono.registrarOperacion("Depósito exitoso de $" + monto + ". Nuevo saldo: $" + saldo);
    }
}