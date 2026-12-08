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
    private int reserva1; //Luego cambiar el tipo de dato a Reserva
    private int reserva2; //Luego cambiar el tipo de dato a Reserva


    // CONSTRUCTOR Preguntar si dejamos que se cree una vivienda con un nombre/nombre no valido y posible solucion
    public Vivienda(String nombre, String localidad, String direccion, int numeroMaxHuespedes, double precioNoche) {
        viviendasCreadas++; //actualizamos el contador viviendasCreadas para que cada vez que se cree una vivienda se sume 1
        identificador = viviendasCreadas; // Asignamos el valor de viviendasCreadas que se va actualizando automaticamente al identificador
        this.nombre = nombre;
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

    // Metodo que sirve para ver las reservas de una vivienda
    // todo public String verReservas();

    // Metodo que comprueba la disponibilidad de una vivienda. Se implementara mas adelante
    // todo public boolean comprobarDisponibilidad();

//    // Metodo para editar todos los datos de una vivienda a la ves
//    protected boolean editarVivienda(String nuevoNombre, String nuevaLocalidad, String nuevaDireccion, int nuevoNumMaxHuespedes,
//                                     double nuevoPrecioNoche) {
//
//        if (nuevoNombre.trim().isEmpty()) return false; // Comprobamos que el nombre no esté vacío
//        if (nuevaLocalidad.trim().isEmpty()) return false; // Comprobamos que la localidad no esté vacía
//        if (nuevaDireccion.trim().isEmpty()) return false; // Comprobamos que la direccion no esté vacía
//        if (nuevoNumMaxHuespedes <= 0) return false; // Comprobamos que el numero maximo de huéspedes sea mayor que 0
//        if (nuevoPrecioNoche <= 0) return false; // Comprobamos que el precio por noche sea mayor que 0
//
//        nombre = nuevoNombre;
//        localidad = nuevaLocalidad;
//        direccion = nuevaDireccion;
//        numeroMaxHuespedes = nuevoNumMaxHuespedes;
//        precioNoche = nuevoPrecioNoche;
//        return true;
//
//    }


    // Metodo para cambiar el nombre a una vivienda
    protected boolean cambiarNombre(String nuevoNombre) {
        if (nuevoNombre.trim().isEmpty()) return false; // Comprobamos que el nombre no esté vacío

        nombre = nuevoNombre;
        return true;
    }

    // Metodo para cambiar la localidad a una vivienda
    protected boolean cambiarLocalidad(String nuevaLocalidad) {
        if (nuevaLocalidad.trim().isEmpty()) return false; // Comprobamos que la localidad no esté vacía

        localidad = nuevaLocalidad;
        return true;
    }

    // Metodo para cambiar la direccion de una vivienda
    protected boolean cambiarDireccion(String nuevaDireccion) {
        if (nuevaDireccion.trim().isEmpty()) return false; // Comprobamos que la direccion no esté vacía

        direccion = nuevaDireccion;
        return true;
    }

    // Metodo para cambiar el número máximo de huéspedes una vivienda
    protected boolean cambiarNumMaxHuespedes(int nuevoNumMaxHuespedes) {
        if (nuevoNumMaxHuespedes <= 0) return false; // Comprobamos que el numero maximo de huéspedes sea mayor que 0

        numeroMaxHuespedes = nuevoNumMaxHuespedes;
        return true;
    }

    // Metodo para cambiar el precio por noche de una vivienda
    protected boolean cambiarPrecioNoche (double nuevoPrecioNoche) {
        if (nuevoPrecioNoche <= 0) return false; // Comprobamos que el precio por noche sea mayor que 0

        precioNoche = nuevoPrecioNoche;
        return true;
    }

    // Metodo pinta vivienda para el usuario (aún quedan añadir algunas funcionalidades)
    public void pintaViviendaUsuario() {
        System.out.print("""
                               /\\
                              /  \\
                             /    \\
                            /      \\
                           /        \\
                          /__________\\
                           |  _  _  |
                           | |_||_| |
                           |   __   |
                           |__|  |__|
            +-------------------------------------------------------+
            | %-53.53s |
            +------------------+------------------------------------+
            | Localidad        | %-34.34s |
            | Dirección        | %-34.34s |
            | Máx. huéspedes   | %-34d |
            | Precio por noche | %-34s |
            | Disponible       | %-34.34s |
            +------------------+------------------------------------+
            """.formatted(
                nombre.toUpperCase(),
                localidad,
                direccion,
                numeroMaxHuespedes,
                String.format("%.2f €", precioNoche),
                estaDisponible ? "Sí" : "No"
        ));
    }

    // Metodo pinta vivienda para el propietario (aún quedan añadir algunas funcionalidades)
    public String pintaViviendaPropietario() {
        System.out.print("""
                               /\\
                              /  \\
                             /    \\
                            /      \\
                           /        \\
                          /__________\\
                           |  _  _  |
                           | |_||_| |
                           |   __   |
                           |__|  |__|
            +-------------------------------------------------------+
            | %-53.53s |
            +------------------+------------------------------------+
            | Identificador    | %-34d |
            | Localidad        | %-34.34s |
            | Dirección        | %-34.34s |
            | Máx. huéspedes   | %-34d |
            | Precio por noche | %-34s |
            | Disponible       | %-34.34s |
            +------------------+------------------------------------+
            """.formatted(
                nombre.toUpperCase(),
                identificador,
                localidad,
                direccion,
                numeroMaxHuespedes,
                String.format("%.2f €", precioNoche),
                estaDisponible ? "Sí" : "No"
        ));
        return null;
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
