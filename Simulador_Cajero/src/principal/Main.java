package principal;

import modelo.Cuenta;
import servicio.CajeroService;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== INICIANDO SIMULADOR DE CAJERO AUTOMÁTICO ===\n");
        
        // Cuenta compartida con saldo inicial de $1000
        Cuenta cuentaCompartida = new Cuenta(1000.0);
        System.out.println("Saldo inicial de la cuenta: $" + cuentaCompartida.consultarSaldo());

        // Simulación 1: Concurrencia (Dos usuarios intentan retirar $800 al mismo tiempo)
        // El saldo es $1000, por lo que solo uno debería tener éxito.
        System.out.println("\n--- PRUEBA 1: Concurrencia ---");
        Thread usuario1 = new Thread(new CajeroService(cuentaCompartida, "Usuario 1 (Esposo)", true, 800.0));
        Thread usuario2 = new Thread(new CajeroService(cuentaCompartida, "Usuario 2 (Esposa)", true, 800.0));

        usuario1.start();
        usuario2.start();

        usuario1.join(); // Esperamos a que los hilos terminen
        usuario2.join();

        // Simulación 2: Validación de excepciones de Dominio y Validación
        System.out.println("\n--- PRUEBA 2: Validaciones y Reglas de Negocio ---");
        Thread usuario3 = new Thread(new CajeroService(cuentaCompartida, "Usuario 3", true, -50.0)); // Invalido
        usuario3.start();
        usuario3.join();

        // Simulación 3: Cuenta bloqueada
        System.out.println("\n--- PRUEBA 3: Cuenta Bloqueada ---");
        cuentaCompartida.setBloqueada(true);
        Thread usuario4 = new Thread(new CajeroService(cuentaCompartida, "Usuario 4", false, 100.0));
        usuario4.start();
        usuario4.join();

        // Damos un tiempo extra breve para que los logs asíncronos terminen de imprimirse
        Thread.sleep(1000); 
        System.out.println("\n=== FIN DE LA SIMULACIÓN ===");
        System.out.println("Saldo final de la cuenta: $" + cuentaCompartida.consultarSaldo());
    }
}