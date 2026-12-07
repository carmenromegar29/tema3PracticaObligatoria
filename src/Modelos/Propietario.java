package Modelos;

public class Propietario {

    // ATRIBUTOS DE CLASE
    private static int propietariosCreados = 0;

    // ATRIBUTOS DE INSTANCIA
    private int identificador;
    private String nombre;
    private String email;
    private String clave;
    private int telefono;
    private Vivienda vivienda;

    // CONSTRUCTOR
    public Propietario(String nombre, String email, String clave, int telefono) {
        propietariosCreados++; // Actualizamos la variable de clase cada vez que se cree un propietario
        identificador = propietariosCreados; // Asignamos el identficador el valor de viviendasCreadas que se actuliza automaticamente al crear un propietario
        this.nombre = nombre;
        this.email = email;
        this.clave = clave;
        this.telefono = telefono;
    }

    // GETTERS & SETTERS
    public static int getPropietariosCreados() {
        return propietariosCreados;
    }

//    public static void setPropietariosCreados(int propietariosCreados) {
//        Propietario.propietariosCreados = propietariosCreados;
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

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

//    public void setVivienda(Vivienda vivienda) {
//        this.vivienda = vivienda;
//    } Este debería dejarlo?

    // OTROS METODOS

    // Metodo que muestra la vivienda del propietario
    public String verVivienda() {
        if (vivienda == null) return "Todavía no has creado ninguna vivienda";

        return vivienda.pintaViviendaPropietario();
    }
}
