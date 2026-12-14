package Utils;

public class Utils {
    public static void limpiaPantalla() {
        for (int i = 0; i < 70; i++) {
            IO.println();
        }
    }

    public static void pulsaTeclaContinuar() {
        IO.println("");
        IO.readln("Pulse una tecla para continuar...");
    }
}
