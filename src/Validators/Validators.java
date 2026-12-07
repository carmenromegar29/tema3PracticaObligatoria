package Validators;

public class Validators {

    // Metodo para validad el nombre de la vivienda
    public boolean esNombreValido(String nombre) {
        nombre = nombre.trim(); // Limpiamos los espacios por delante y por detras

        if (nombre.length() < 5) return false; // Si la longitud del nombre es menor que 5, el nombre no es valido

        int contadorLetras = 0;
        for (int i = 0; i < nombre.length(); i++) { // Recorremos el nombre buscando si tiene letras y cuantas tiene
            if (Character.isLetter(nombre.charAt(i))) contadorLetras++;
        }

        if (contadorLetras < 3) return false; // Si el nombre tiene menos de 3 letras no es valido

        return true;
    }

}
