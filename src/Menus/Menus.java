package Menus;

public class Menus {

    public static String mostrarMenuPrincipal() {
        return """
                        ╔══════════════════════════════════════════════╗
                        ║                   ♡ Homi ♡                   ║
                        ║          Encuentra tu lugar especial         ║
                        ║                     /\\\\                      ║
                        ║                    /  \\\\                     ║
                        ║                   /____\\\\                    ║
                        ║                   |    ||                    ║
                        ║                  _|_[]_||_                   ║
                        ╠══════════════════════════════════════════════╣
                        ║  - + - + - + - MENÚ PRINCIPAL - + - + - + -  ║
                        ║       [1] Iniciar sesión                     ║
                        ║       [2] Registrarse como usuario           ║
                        ║       [3] Registrarse como propietario       ║
                        ╚══════════════════════════════════════════════╝
                """;
    }

    public static String menuSeleccionTipoRegistro() {
        return """
                        ╔══════════════════════════════════════════════╗
                        ║                                              ║
                        ║             TIPO DE REGISTRO                 ║
                        ║                                              ║
                        ║          ¿Qué tipo de cuenta deseas?         ║
                        ║                                              ║
                        ║               [1] Usuario                    ║
                        ║                                              ║
                        ║               [2] Propietario                ║
                        ║                                              ║
                        ║               [3] Salir                      ║
                        ║                                              ║
                        ╚══════════════════════════════════════════════╝
                """;
    }
}
