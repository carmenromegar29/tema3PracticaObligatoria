package Modelos;

import java.time.LocalDate;

public class Propietario {

    // ATRIBUTOS DE CLASE
    private static int propietariosCreados = 0;

    // ATRIBUTOS DE INSTANCIA
    private int identificador;
    private String nombre;
    private String email;
    private String clave;
    private String telefono;
    private Vivienda vivienda;

    // CONSTRUCTOR
    public Propietario(String nombre, String email, String clave, String telefono) {
        propietariosCreados++; // Actualizamos la variable de clase cada vez que se cree un propietario
        identificador = propietariosCreados; // Asignamos al identficador el valor de propietariosCreados que se actuliza automaticamente al crear un propietario
        this.nombre = nombre;
        this.email = email;
        this.clave = clave;
        this.telefono = telefono;
    }

    // GETTERS & SETTERS
    public static int getPropietariosCreados() {
        return propietariosCreados;
    }
    public static void setPropietariosCreados(int propietariosCreados) {
        Propietario.propietariosCreados = propietariosCreados;
    }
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
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getClave() {
        return clave;
    }
    public void setClave(String clave) {
        this.clave = clave;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public Vivienda getVivienda() {
        return vivienda;
    }
    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    // OTROS MÉTODOS

    // Metodo para cancelar una reserva.
    public void cancelarReserva(int id) {
        if (vivienda != null) vivienda.cancelarReserva(id);
    };

    // Metodo que devuelve true si se le pasa el id de la vivienda del propietario.
    public boolean viviendaTieneId(String id) {
        return (vivienda != null && String.valueOf(vivienda.getIdentificador()).equals(id));
    }

    // Metodo para validar si el email y contraseña introducidas son las de un propietario.
    public boolean validarAcceso(String email, String clave) {
        return email.equalsIgnoreCase(this.email) && clave.equals(this.clave);
    }

    // Metodo que valida si el email que se le pasa como parámetro ya lo usa un propietario.
    public boolean usaEmail(String email) {
        return email.equalsIgnoreCase(this.email);
    }

    // Metodo que muestra la vivienda del propietario
    public String verVivienda() {
        if (vivienda == null) return "Todavía no has creado ninguna vivienda";

        return vivienda.pintaViviendaPropietario();
    }


    // Metodo que permite al propietario dar de alta una vivienda
    public boolean crearVivienda(String nombre, String localidad, String direccion, int numeroMaxHuespedes, double precioNoche) {
        if (vivienda != null) return false;

        vivienda = new Vivienda(nombre, localidad, direccion, numeroMaxHuespedes, precioNoche);
        return true;
    }


    // Metodo para cambiar el nombre a una vivienda
    public boolean cambiarNombreVivienda(String nuevoNombreVivienda) {
        if (vivienda == null) return false;

        vivienda.cambiarNombre(nuevoNombreVivienda);
        return true;
    }

    // Metodo para cambiar la localidad a una vivienda
    public boolean cambiarLocalidadVivienda(String nuevaLocalidadVivienda) {
        if (vivienda == null) return false;

        vivienda.cambiarLocalidad(nuevaLocalidadVivienda);
        return true;
    }

    // Metodo para cambiar la direccion a una vivienda
    public boolean cambiarDireccionVivienda(String nuevaDireccionVivienda) {
        if (vivienda == null) return false;

        vivienda.cambiarDireccion(nuevaDireccionVivienda);
        return true;
    }

    // Metodo para cambiar el número máximo de huéspedes a una vivienda
    public boolean cambiarNumMaxHuespedesVivienda(int nuevoNumMaxHuspedesVivienda) {
        if (vivienda == null) return false;

        vivienda.cambiarNumMaxHuespedes(nuevoNumMaxHuspedesVivienda);
        return true;
    }

    // Metodo para cambiar el precio por noche a una vivienda
    public boolean cambiarPrecioNocheVivienda(double nuevoPrecioNocheVivienda) {
        if (vivienda == null) return false;

        vivienda.cambiarPrecioNoche(nuevoPrecioNocheVivienda);
        return true;
    }

    // todo metodo verReservas
    // todo metodo disponibilidad
    // todo metodo noDisponibilidad
    // todo metodo establecerPeriodoNoDisponible

    // Metodo para cambiar el nombre a un propietario
    public boolean cambiarNombre(String nuevoNombrePropietario) {
        if (nombre == null) return false;
        if (nuevoNombrePropietario.trim().isEmpty()) return false;

        nombre = nuevoNombrePropietario;
        return true;
    }

    // Metodo para cambiar el email a un propietario
    public boolean cambiarEmail(String nuevoEmailPropietario) {
        if (email == null) return false;
        if (nuevoEmailPropietario.trim().isEmpty()) return false;

        email = nuevoEmailPropietario;
        return true;
    }

    // Metodo para cambiar el telefono a un propietario
    public boolean cambiarTelefono(String nuevoTelefonoPropietario) {
        if (telefono == null) return false;
        if (telefono.length() < 9) return false;

        telefono = nuevoTelefonoPropietario;
        return true;
    }

    // Metodo para cambiar la clave a un propietario
    public boolean cambiarClave(String nuevaClavePropietario) {
        if (clave == null) return false;
        if (nuevaClavePropietario.trim().isEmpty()) return false;

        clave = nuevaClavePropietario;
        return true;
    }

    // Metodo que establece un periodo de no disponibilidad en la vivienda del propietario.
    public boolean establecerPeriodoNoDisponibilidad(int numNoches, LocalDate fechaEntrada) {
        // Si las 2 reservas están ocupadas, devolvemos false.
        if (vivienda.getReserva1() != null && vivienda.getReserva2() != null) return false;

        Reserva reservaPeriodoNoDisponibilidad = new Reserva(numNoches, fechaEntrada, vivienda);
        // Si las 2 reservas están libres, la guardamos en la primera.
        if (vivienda.getReserva1() == null && vivienda.getReserva2() == null) {
            vivienda.setReserva1(reservaPeriodoNoDisponibilidad);
            return true;
        }
        // Si solo la primera está libre validamos que no se solape con la segunda.
        if (vivienda.getReserva1() == null && !vivienda.getReserva2().seSolapaCon(reservaPeriodoNoDisponibilidad)) {
            vivienda.setReserva1(reservaPeriodoNoDisponibilidad);
            return true;
        }
        // Si solo la segunda está libre validamos que no se solape con la primera.
        if (vivienda.getReserva2() == null && !vivienda.getReserva1().seSolapaCon(reservaPeriodoNoDisponibilidad)) {
            vivienda.setReserva2(reservaPeriodoNoDisponibilidad);
            return true;
        }
        // Si se solapa con ambas devolvemos false.
        return false;
    }

    // Metodo que comprueba si el propietario tiene su vivienda en la ciudad buscada.
    public boolean tieneViviendaEn(String localidad) {
        if (vivienda == null) return false;
        return vivienda.getLocalidad().equalsIgnoreCase(localidad);
    }

    public String pintaPropietario() {
        return """
                           ✧ ･ ♡ ･ ✧         ✧ ･ ♡ ･ ✧
                         ☆           ･     ･           ☆
                         ･              ♡              ･
                          ✧           ∧,,,∧           ✧
                           ･        ( • · • )         ･
                            ♡        /   づ♡        ♡
                              ✧                   ✧
                                ･ ♡           ♡ ･
                                      ･ ☆ ･
            +-------------------------------------------------------+
            |              ♡  PERFIL DE PROPIETARIO  ♡              |
            +------------------+------------------------------------+
            | Nombre           | %-34.34s |
            | Identificador    | %-34d |
            | Email            | %-34.34s |
            | Teléfono         | %-34.34s |
            +------------------+------------------------------------+
            """.formatted(
                nombre,
                identificador,
                email,
                telefono
        );
    }

    public String pintaPropietarioAdmin() {
        return """
            +------------------+------------------------------------+
            | Nombre           | %-34.34s |
            | Email            | %-34.34s |
            | Teléfono         | %-34.34s |
            | Clave            | %-34.34s |
            +------------------+------------------------------------+
            
            """.formatted(
                nombre,
                email,
                telefono,
                clave
        );
    }







}
