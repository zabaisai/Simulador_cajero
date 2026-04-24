package servicio;

public class LoggerAsincrono {
    // Registra eventos en un hilo secundario para no bloquear el cajero
    public static void registrarOperacion(String mensaje) {
        new Thread(() -> {
            try {
                // Simulamos el tiempo que tarda en escribir en un archivo o base de datos
                Thread.sleep(500);
                System.out.println("[LOG ASÍNCRONO - " + Thread.currentThread().getName() + "] " + mensaje);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}