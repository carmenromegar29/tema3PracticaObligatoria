package Modelos;

public class Usuario {

    // ATRIBUTOS DE CLASE
    private static int usuariosCreados = 0;

    // ATRIBUTOS DE INSTANCIA
    private int identificador;
    private String nombre;
    private String email;
    private String clave;
    private String telefono;
    private Reserva reserva1;
    private Reserva reserva2;

    // CONSTRUCTOR
    public Usuario(String nombre, String email, String clave, String telefono) {
        usuariosCreados++; // Actualizamos la variable de clase cada vez que se cree un usuario
        identificador = usuariosCreados; // Asignamos al identficador el valor de usuariosCreados que se actuliza automaticamente al crear un propietario
        this.nombre = nombre;
        this.email = email;
        this.clave = clave;
        this.telefono = telefono;
    }

    // GETTERS && SETTERS
    public static int getUsuariosCreados() {
        return usuariosCreados;
    }
    public static void setUsuariosCreados(int usuariosCreados) {
        Usuario.usuariosCreados = usuariosCreados;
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
    public Reserva getReserva1() {
        return reserva1;
    }
    public void setReserva1(Reserva reserva1) {
        this.reserva1 = reserva1;
    }
    public Reserva getReserva2() {
        return reserva2;
    }
    public void setReserva2(Reserva reserva2) {
        this.reserva2 = reserva2;
    }

    // OTROS MÉTODOS

    // metodo para ver las reservas de un usuario;
    public String verReservas() {
        String pintaReservas = "";

        if (reserva1 != null) pintaReservas += "\n" + reserva1.pintarReserva();
        if (reserva2 != null) pintaReservas += "\n" + reserva2.pintarReserva();
        if (reserva1 == null && reserva2 == null) pintaReservas += "No tiene ninguna reserva activa";

        return pintaReservas;

    }

    // Metodo que completa una reserva para el usuario.
    public void completarReserva(Reserva reserva, Vivienda vivienda) {
        // Asignamos a la reserva el nombre de la vivienda.
        reserva.setNombreVivienda(vivienda.getNombre());
        // Guardamos la reserva en el usuario.
        if (reserva1 == null) this.setReserva1(reserva);
        else this.setReserva2(reserva);
        // Guardamos la reserva en la vivienda.
        if (vivienda.getReserva1() == null) vivienda.setReserva1(reserva);
        else vivienda.setReserva2(reserva);
    }

    // Metodo para cancelar una reserva.
    public void cancelarReserva(int id) {
        if (reserva1 != null && reserva1.getID() == id) reserva1 = null;
        if (reserva2 != null && reserva2.getID() == id) reserva2 = null;
    };

    // Metodo para validar si el email y contraseña introducidas son las de un usuario.
    public boolean validarAcceso(String email, String clave) {
        return email.equalsIgnoreCase(this.email) && clave.equals(this.clave);
    }

    // Metodo que valida si el email que se le pasa como parámetro ya lo usa un usuario.
    public boolean usaEmail(String email) {
        return email.equalsIgnoreCase(this.email);
    }

    // Metodo para cambiar el nombre a un usuario
    public boolean cambiarNombre(String nuevoNombreUsuario) {
        if (nuevoNombreUsuario.trim().isEmpty()) return false;

        nombre = nuevoNombreUsuario;
        return true;
    }

    // Metodo para cambiar el email a un usuario
    public boolean cambiarEmail(String nuevoEmailUsuario) {
        if (nuevoEmailUsuario.trim().isEmpty()) return false;

        email = nuevoEmailUsuario;
        return true;
    }

    // Metodo para cambiar el telefono a un usuario
    public boolean cambiarTelefono(String nuevoTelefonoUsuario) {
        if (nuevoTelefonoUsuario.length() < 9) return false;

        telefono = nuevoTelefonoUsuario;
        return true;
    }

    // Metodo para cambiar la clave a un usuario
    public boolean cambiarClave(String nuevaClaveUsuario) {
        if (nuevaClaveUsuario.trim().isEmpty()) return false;

        clave = nuevaClaveUsuario;
        return true;
    }

    public String pintaUsuario() {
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
            |                ♡  PERFIL DE USUARIO  ♡                |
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

    public String pintaUsuarioAdmin() {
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
