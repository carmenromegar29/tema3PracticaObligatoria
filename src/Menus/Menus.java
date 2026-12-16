package Menus;

public class Menus {

    public static String mostrarMenuPrincipal() {
        return """
                                          ♡ Homi ♡
                                  Encuentra tu lugar especial
                
                                             /\\\\
                                            /  \\\\
                                           /____\\\\
                                           |    ||
                                          _|_[]_||_
                        ╔══════════════════════════════════════════════╗
                        ║  - + - + - + - MENÚ PRINCIPAL - + - + - + -  ║
                        ║  [1] Iniciar sesión                          ║
                        ║  [2] Registrarse como usuario                ║
                        ║  [3] Registrarse como propietario            ║
                        ╚══════════════════════════════════════════════╝
                """;
    }

    public static String mostrarMenuUsuario(String nombre) {
        return """
                        ♡ ¡Bienvenid@ %s, busque un alojamiento para sus próximas vacaciones! ♡
                        ╔══════════════════════════════════════════════╗
                        ║  - + - + - +   MENÚ DE USUARIO   + - + - + - ║
                        ║  [1] Buscar un alojamiento                   ║
                        ║  [2] Ver mis reservas                        ║
                        ║  [3] Cancelar una reserva                    ║
                        ║  [4] Ver mi perfil                           ║
                        ║  [5] Modificar mi perfil                     ║
                        ║  [6] Cerrar sessión                          ║
                        ╚══════════════════════════════════════════════╝
                """.formatted(nombre);
    }

    public static String mostrarMenuPropietario(String nombre) {
        return """
                        ♡ ¡Bienvenid@ %s, gestione sus viviendas en alquiler! ♡
                        ╔══════════════════════════════════════════════╗
                        ║  - + - + -   MENÚ DE PROPIETARIO   - + - + - ║
                        ║  [1] Añadir vivienda                         ║
                        ║  [2] Ver mi vivienda y sus reservas          ║
                        ║  [3] Editar mi vivienda                      ║
                        ║  [4] Establecer un periodo de no             ║
                        ║      disponibilidad para mi vivienda         ║
                        ║  [5] Ver mi perfil                           ║
                        ║  [6] Modificar mi perfil                     ║
                        ║  [7] Cerrar sesión                           ║
                        ╚══════════════════════════════════════════════╝
                """.formatted(nombre);
    }

    public static String mostrarMenuAdministrador(String nombre) {
        return """
                        ♡ ¡Bienvenid@ %s, perfil de administración! ♡
                        ╔══════════════════════════════════════════════╗
                        ║  - + - + -  MENÚ DE ADMINISTRADOR  - + - + - ║
                        ║  [1] Ver todas las viviendas en alquiler     ║
                        ║  [2] Ver todos los usuarios del sistema      ║
                        ║  [3] Ver todas las reservas de viviendas     ║
                        ║  [4] Cancelar una reserva                    ║
                        ║  [5] Cerrar sesión                           ║
                        ║  [6] Apagar el programa                      ║
                        ╚══════════════════════════════════════════════╝
                """.formatted(nombre);
    }

    public static String mostrarEditarPerfil() {
        return """
                        ╔══════════════════════════════════════════════╗
                        ║     - + - + -   EDITAR PERFIL   - + - + -    ║
                        ║  [1] Cambiar nombre                          ║
                        ║  [2] Cambiar email                           ║
                        ║  [3] Cambiar telefono                        ║
                        ║  [4] Cambiar clave                           ║
                        ║  [5] Salir                                   ║
                        ╚══════════════════════════════════════════════╝
                """;
    }

    public static String mostrarEditarVivienda() {
        return """
                        ╔══════════════════════════════════════════════╗
                        ║   - + - + -   EDITAR VIVIENDA   - + - + -    ║
                        ║  [1] Cambiar nombre                          ║
                        ║  [2] Cambiar localidad                       ║
                        ║  [3] Cambiar dirección                       ║
                        ║  [4] Cambiar número máximo de huéspedes      ║
                        ║  [5] Cambiar precio por noche                ║
                        ║  [6] Salir                                   ║
                        ╚══════════════════════════════════════════════╝
                """;
    }
}
