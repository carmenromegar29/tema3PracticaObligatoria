package Modelos;

public class Vivienda {

    // ATRIBUTOS DE CLASE
    private static int viviendasCreadas = 0;

    // ATRIBUTOS DE INSTANCIA
    private int identificador;
    private String nombre;
    private String localidad;
    private String direccion; // Preguntar a Carlos si pongo solo un String, o lo pongo como calle y numero
    private int numeroMaxHuespedes;
    private double precioNoche;
    private boolean estaDisponible;


    // CONSTRUCTOR Preguntar si dejamos que se cree una vivienda con un nombre/nombre no valido y posible solucion
    public Vivienda(String nombre, String localidad, String direccion, int numeroMaxHuespedes, double precioNoche) {
        viviendasCreadas++; //actualizamos el contador viviendasCreadas para que cada vez que se cree una vivienda se sume 1
        identificador = viviendasCreadas; // Asignamos el valor de viviendasCreadas que se va actualizando automaticamente al identificador

        // Validamos que el nombre introducido sea valido. Si no lo es, se actualiza el nombre a "nombre no valido"
        // Que luego el propietario podra cambiar en su menu
        if (esNombreValido(nombre)) this.nombre = nombre;
        else this.nombre = "Nombre no valido";

        this.localidad = localidad;
        this.direccion = direccion;
        this.numeroMaxHuespedes = numeroMaxHuespedes;
        this.precioNoche = precioNoche;
        estaDisponible = true;
    }

    // GETTERS & SETTERS

    public static int getViviendasCreadas() {
        return viviendasCreadas;
    }

//    public static void setViviendasCreadas(int viviendasCreadas) { Habria que quitarlo?
//        Vivienda.viviendasCreadas = viviendasCreadas;
//    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumeroMaxHuespedes() {
        return numeroMaxHuespedes;
    }

    public void setNumeroMaxHuespedes(int numeroMaxHuespedes) {
        this.numeroMaxHuespedes = numeroMaxHuespedes;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public boolean isEstaDisponible() {
        return estaDisponible;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }

    // OTROS METODOS

    // Metodo que comprueba la disponibilidad de una vivienda. Se implementara mas adelante
    //public boolean comprobarDisponibilidad();

    // Metodo para validad el nombre de la vivienda
    protected boolean esNombreValido(String nombre) {
        nombre = nombre.trim(); // Limpiamos los espacios por delante y por detras

        if (nombre.length() < 5) return false; // Si la longitud del nombre es menor que 5, el nombre no es valido

        int contadorLetras = 0;
        for (int i = 0; i < nombre.length(); i++) { // Recorremos el nombre buscando si tiene letras y cuantas tiene
            if (Character.isLetter(nombre.charAt(i))) contadorLetras++;
        }

        if (contadorLetras < 3) return false; // Si el nombre tiene menos de 3 letras no es valido

        return true;
    }

    // Metodo para cambiar el nombre a una vivienda
    protected boolean cambiarNombre(String nuevoNombre) {
        if (!esNombreValido(nuevoNombre)) return false; // Comprobamos que el nombre sea valido antes de cambiarlo

        nombre = nuevoNombre;
        return true;
    }

    @Override
    public String toString() {
        return "Vivienda{" +
                "identificador=" + identificador +
                ", nombre='" + nombre + '\'' +
                ", localidad='" + localidad + '\'' +
                ", direccion='" + direccion + '\'' +
                ", numeroMaxHuespedes=" + numeroMaxHuespedes +
                ", precioNoche=" + precioNoche +
                ", estaDisponible=" + estaDisponible +
                '}';
    }


}
