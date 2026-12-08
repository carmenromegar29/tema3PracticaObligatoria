package Menus;

import Models.Usuario;

public class MenuUsuario {

    // Método que pinta la bienvenida al usuario.
    public static String bienvenida() {
        return "Bienvenida Lucía, busque un alojamiento para sus próximas vacaciones";
    }

    // Método que pinta el menú de usuario.
    public static String menuPrincipal() {
        return """
                MENÚ PRINCIPAL
                1.- Búsqueda de alojamientos
                2.- Ver mis reservas
                3.- Modificar mis reservas
                4.- Ver mi perfil
                5.- Modificar mi perfil
                6.- Cerrar sesión
                \n
                Introduce una opción:\s""";
    }
}
