package Validators;

public class Validators {

    // Metodo para validar el nombre de la vivienda
    public static boolean esNombreValido(String nombre) {
       if (nombre.isBlank()) return false;

        return true;
    }

    // Metodo para validar la localidad de la vivienda
    public static boolean esLocalidadValida(String localidad) {
        if (localidad.isBlank()) return false;

        return true;
    }

    // Metodo para validar el la direccion de la vivienda
    public static boolean esDireccionValida(String direccion) {
        if (direccion.isBlank()) return false;

        return true;
    }

    // Metodo para validar el numero maximo de huespedes de la vivienda
    public static boolean esNumMaxHuespedesValido(int numMaxHuespedes) {
        if (numMaxHuespedes <= 0) return false;

        return true;
    }

    // Metodo para validar el precio por noche de la vivienda
    public static boolean esPrecioValido(double precioNoche) {
        if (precioNoche <= 0) return false;

        return true;
    }

}
