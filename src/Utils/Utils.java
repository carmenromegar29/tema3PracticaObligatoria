package Utils;

public class Utils {

    // Método que limpia la pantalla.
    public static void limpiaPantalla() {
        for (int i = 0; i < 100; i++) {
            IO.println();
        }
    }

    // Método que pide pulsar ENTER para continuar.
    public static void continuar() {
        IO.readln("Pulsa ENTER para continuar.");
    }

    // Método que pide pulsar ENTER para continuar tras elegir una opción inválida.
    public static void opcionInvalida() {
        IO.readln("Opción inválida. Pulsa ENTER para continuar.");
    }
}
