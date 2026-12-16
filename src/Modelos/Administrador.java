package Modelos;

public class Administrador {

    // ATRIBUTOS DE CLASE
    private static int administradoresCreados = 0;

    // ATRIBUTOS DE INSTANCIA
    private int identificador;
    private String nombre;
    private String email;
    private String clave;
    private String telefono;

    // CONSTRUCTOR
    public Administrador(String nombre, String email, String clave, String telefono) {
        administradoresCreados++; // Actualizamos la variable de clase cada vez que se cree un usuario
        identificador = administradoresCreados; // Asignamos al identficador el valor de usuariosCreados que se actuliza automaticamente al crear un propietario
        this.nombre = nombre;
        this.email = email;
        this.clave = clave;
        this.telefono = telefono;
    }

    // GETTERS & SETTERS
    public static int getAdministradoresCreados() {
        return administradoresCreados;
    }

    public static void setAdministradoresCreados(int administradoresCreados) {
        Administrador.administradoresCreados = administradoresCreados;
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

    // OTROS METODOS

    public boolean validarAcceso(String email, String clave) {
        return email.equalsIgnoreCase(this.email) && clave.equals(this.clave);
    }

    // Metodo que devuelve true si existen reservas registradas en el sistema.
    public boolean existenReservas(Propietario propietario1, Propietario propietario2) {
        if (propietario1 != null && propietario1.getVivienda() != null) {
            if (propietario1.getVivienda().getReserva1() != null) return true;
            if (propietario1.getVivienda().getReserva2() != null) return true;
        }
        if (propietario2 != null && propietario2.getVivienda() != null) {
            if (propietario2.getVivienda().getReserva1() != null) return true;
            if (propietario2.getVivienda().getReserva2() != null) return true;
        }
        return false;
    }

    // Metodo que devuelve las reservas guardadas en el sistema.
    public String pintaReservasExistentes(Propietario propietario1, Propietario propietario2) {
        if (!existenReservas(propietario1, propietario2)) return "No hay reservas registradas.";

        String pintaReservas = "";

        if (propietario1 != null && propietario1.getVivienda() != null) {
            if (propietario1.getVivienda().getReserva1() != null) {
                pintaReservas += propietario1.getVivienda().getReserva1().muestraReserva();
            }
            if (propietario1.getVivienda().getReserva2() != null) {
                pintaReservas += propietario1.getVivienda().getReserva2().muestraReserva();
            }
        }
        if (propietario2 != null && propietario2.getVivienda() != null) {
            if (propietario2.getVivienda().getReserva1() != null) {
                pintaReservas += propietario2.getVivienda().getReserva1().muestraReserva();
            }
            if (propietario2.getVivienda().getReserva2() != null) {
                pintaReservas += propietario2.getVivienda().getReserva2().muestraReserva();
            }
        }
        return pintaReservas;
    }


    // Metodo toString
    @Override
    public String toString() {
        return "Administrador{" +
                "identificador=" + identificador +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", clave='" + clave + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
