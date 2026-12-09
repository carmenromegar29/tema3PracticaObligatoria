import Menus.Menus;
import Modelos.Propietario;
import Modelos.Usuario;
import Utils.Utils;

void main() {

    // DECLARACION DE VARIABLES
    int opcionMenuPrincipal = 0;
    boolean apagarPrograma = false, emailLibre = false, logeado = false;
    Usuario usuario1 = null, usuario2 = null, usuarioLogeado = null;
    Propietario propietario1 = null, propietario2 = null, propietarioLogeado = null;
    int tipoRegistro;
    String emailTeclado, nombreTeclado, claveTeclado1, claveTeclado2, telefonoTeclado;
    final String USUARIO_ADMIN = "admin", CLAVE_ADMIN = "admin";

    do {
        Utils.limpiaPantalla();

        IO.println(Menus.mostrarMenuPrincipal());
        opcionMenuPrincipal = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

        Utils.limpiaPantalla();

        switch (opcionMenuPrincipal) {
            case 1: // Inicio de sesión
                do {
                    logeado = false;
                    emailTeclado = IO.readln("Introduce tu email o 'salir': ");
                    if (!emailTeclado.equalsIgnoreCase("salir")) {

                    }

                } while (!emailTeclado.equalsIgnoreCase("salir") && !logeado);
                break;

            case 2: // Registro
                do {
                    Utils.limpiaPantalla();
                    IO.println(Menus.menuSeleccionTipoRegistro());
                    tipoRegistro = Integer.parseInt(IO.readln("Elige el tipo que desee: "));

                    switch (tipoRegistro) {
                        case 1, 2:
                            if (tipoRegistro == 1 && Usuario.getUsuariosCreados() == 2) {
                                IO.println("Número máximos de usuarios alcanzado.");
                                Utils.pulsaTeclaContinuar();
                            } else if (tipoRegistro == 2 && Propietario.getPropietariosCreados() == 2) {
                                IO.println("Número máximos de propietarios alcanzado.");
                                Utils.pulsaTeclaContinuar();

                            } else if (tipoRegistro == 1 || tipoRegistro == 2) {
                                do { // Pedimos el email a registrar por teclado.
                                    emailTeclado = IO.readln("Introduce tu email o 'salir': ");
                                    emailLibre = false;
                                    // Validamos que ese email no esté ya registrado.
                                    if (usuario1 != null && usuario1.usaEmail(emailTeclado)) {
                                        IO.println("ERROR: email ya en uso.");
                                    } else if (usuario2 != null && usuario2.usaEmail(emailTeclado)) {
                                        IO.println("ERROR: email ya en uso.");
                                    } else if (propietario1 != null && propietario1.usaEmail(emailTeclado)) {
                                        IO.println("ERROR: email ya en uso.");
                                    } else if (propietario2 != null && propietario2.usaEmail(emailTeclado)) {
                                        IO.println("ERROR: email ya en uso.");
                                    } else emailLibre = true;
                                } while (!emailTeclado.equalsIgnoreCase("salir") && !emailLibre);

                                if (emailLibre) { // Pedimos los demás datos para completar el registro.
                                    nombreTeclado = IO.readln("Introduce tu nombre: ");
                                    telefonoTeclado = IO.readln("Introduce tu teléfono: ");
                                    do { // Pedimos al usuario su contraseña 2 veces.
                                        claveTeclado1 = IO.readln("Crea tu contraseña: ");
                                        claveTeclado2 = IO.readln("Repite tu contraseña: ");
                                        if (!claveTeclado1.equals(claveTeclado2)) IO.println("ERROR: Las contraseñas no coinciden.");
                                    } while (!claveTeclado1.equals(claveTeclado2));

                                    switch (tipoRegistro) {
                                        case 1: // Registro de usuario
                                            if (usuario1 != null) usuario1 = new Usuario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                                            else usuario2 = new Usuario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                                            break;
                                        case 2: // Registro de propietario
                                            if (propietario1 != null) propietario1 = new Propietario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                                            else propietario2 = new Propietario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                                            break;
                                    }
                                    IO.println("¡Registro completado con éxito!");
                                } Utils.pulsaTeclaContinuar();
                            }
                            break;
                        case 3:
                            break;

                        default:
                            IO.println("Opción inválida.");
                            Utils.pulsaTeclaContinuar();
                            break;
                    }
                } while (tipoRegistro != 3);
        }



    } while (!apagarPrograma);
}