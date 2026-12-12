import Menus.Menus;
import Modelos.Propietario;
import Modelos.Reserva;
import Modelos.Usuario;
import Modelos.Vivienda;
import Utils.Utils;

void main() {

    // DECLARACIÓN DE VARIABLES
    int opcionMenuPrincipal = 0, tipoLogin, tipoRegistro, opcionUsuario = 0, opcionPropietario = 0, opcionAdmin = 0;
    Usuario usuario1 = null, usuario2 = null, usuarioLogeado = null;
    Propietario propietario1 = null, propietario2 = null, propietarioLogeado = null;
    Vivienda viviendaActual = null;
    Reserva reservaActual = null;
    String emailTeclado, nombreTeclado, claveTeclado1, claveTeclado2, telefonoTeclado;
    final String EMAIL_ADMIN = "admin", CLAVE_ADMIN = "admin";

    // Damos la opción de arrancar con valores de prueba.
    String inicioDePrueba = IO.readln("¿Quieres arrancar el programa con valores de prueba? (s/n): ");
    if (inicioDePrueba.equalsIgnoreCase("s")) {
        usuario1 = new Usuario("Pepe", "pepe@gmail.com", "pass", "555121212");
        propietario1 = new Propietario("Lola", "lola@gmail.com", "pass", "555343434");
    }

    // Iniciamos el menú principal.
    do {
        // Usaremos estas variables para entrar a los menús correspondientes tras seleccionar la opción deseada.
        tipoLogin = 0; // 1: Usuario - 2: Propietario - 3: Administrador
        tipoRegistro = 0; // 1: Usuario - 2: Propietario
        usuarioLogeado = null;
        propietarioLogeado = null;

        Utils.limpiaPantalla();
        IO.println(Menus.mostrarMenuPrincipal());
        opcionMenuPrincipal = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

        switch (opcionMenuPrincipal) {

            case 1: // Iniciar sesión
                // Pedimos el email y la contraseña.
                emailTeclado = IO.readln("Introduce tu email: ");
                claveTeclado1 = IO.readln("Introduce tu contraseña: ");

                // Comparamos el email y contraseña con los datos de los usuarios registrados.
                // No hacen falta else-if porque en el registro validamos que no pueda repetirse un email en uso.
                if (usuario1 != null && usuario1.validarAcceso(emailTeclado, claveTeclado1)) {
                    usuarioLogeado = usuario1;
                    tipoLogin = 1;
                }
                if (usuario2 != null && usuario2.validarAcceso(emailTeclado, claveTeclado1)) {
                    usuarioLogeado = usuario2;
                    tipoLogin = 1;
                }

                // Comparamos el email y contraseña con los datos de los propietarios registrados.
                if (propietario1 != null && propietario1.validarAcceso(emailTeclado, claveTeclado1)) {
                    propietarioLogeado = propietario1;
                    tipoLogin = 2;
                }
                if (propietario2 != null && propietario2.validarAcceso(emailTeclado, claveTeclado1)) {
                    propietarioLogeado = propietario2;
                    tipoLogin = 2;
                }

                // Comparamos el email y contraseña con los datos del administrador.
                if (emailTeclado.equals(EMAIL_ADMIN) && claveTeclado1.equals(CLAVE_ADMIN)) tipoLogin = 3;

                // Si no se introducen email y contraseña correctos.
                if (tipoLogin == 0) {
                    IO.println("\nEmail y/o contraseña incorrectos.");
                    Utils.pulsaTeclaContinuar();
                }
                break;

            case 2: // Registrarse como usuario.
                if (Usuario.getUsuariosCreados() == 2) { // Comprobamos si se pueden registrar más usuarios.
                    IO.println("Número máximos de usuarios alcanzado.");
                    Utils.pulsaTeclaContinuar();
                } else tipoRegistro = 1;
                break;

            case 3: // Registrarse como propietario.
                if (Propietario.getPropietariosCreados() == 2) { // Comprobamos si se pueden registrar más propietarios.
                    IO.println("Número máximos de propietarios alcanzado.");
                    Utils.pulsaTeclaContinuar();
                } else tipoRegistro = 2;
                break;

            default:
                IO.println("Opción inválida.");
                Utils.pulsaTeclaContinuar();
                break;

        }

        // Acceso al menu de usuario.
        if (tipoLogin == 1) {
            do {
                Utils.limpiaPantalla();
                IO.println(Menus.mostrarMenuUsuario(usuarioLogeado.getNombre()));
                opcionUsuario = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

                switch (opcionUsuario) {
                    case 1:
                        break;

                    case 2:
                        break;

                    case 3:
                        break;

                    case 4:
                        break;

                    case 5:
                        break;

                    case 6:
                        IO.println("¡Hasta luego %s!".formatted(usuarioLogeado.getNombre()));
                        Utils.pulsaTeclaContinuar();
                        break;

                    default:
                        IO.println("Opción inválida.");
                        Utils.pulsaTeclaContinuar();
                        break;
                }
            } while (opcionUsuario != 6);
        }

        // Acceso al menu de propietario.
        if (tipoLogin == 2) {
            do {
                Utils.limpiaPantalla();
                IO.println(Menus.mostrarMenuPropietario(propietarioLogeado.getNombre()));
                opcionPropietario = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

                switch (opcionPropietario) {
                    case 1:
                        break;

                    case 2:
                        break;

                    case 3:
                        break;

                    case 4:
                        break;

                    case 5:
                        break;

                    case 6:
                        break;

                    case 7:
                        IO.println("¡Hasta luego %s!".formatted(propietarioLogeado.getNombre()));
                        Utils.pulsaTeclaContinuar();
                        break;

                    default:
                        IO.println("Opción inválida.");
                        Utils.pulsaTeclaContinuar();
                        break;
                }
            } while (opcionPropietario != 7);
        }

        // Acceso al menu de administrador.
        if (tipoLogin == 3) {
            do {
                Utils.limpiaPantalla();
                IO.println(Menus.mostrarMenuAdministrador("Carlos"));
                opcionAdmin = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

                switch (opcionAdmin) {
                    case 1:
                        break;

                    case 2:
                        break;

                    case 3:
                        break;

                    case 4:
                        break;

                    case 5:
                        IO.println("¡Hasta luego %s!".formatted("Carlos"));
                        Utils.pulsaTeclaContinuar();
                        break;

                    case 6:
                        IO.println("Apagando el programa...");
                        break;

                    default:
                        IO.println("Opción inválida.");
                        Utils.pulsaTeclaContinuar();
                        break;
                }
            } while (opcionUsuario != 5 && opcionUsuario != 6);
        }

        // Comienzo del registro de usuario o propietario.
        if (tipoRegistro == 1 || tipoRegistro == 2) {
            // Variables del registro.
            boolean cancelarRegistro = false;
            boolean emailLibre = false;

            do { // Pedimos el email a registrar por teclado.
                emailLibre = true;
                emailTeclado = IO.readln("Introduce tu email o 'cancelar': ");

                // Si se introduce "cancelar", se vuelve al menú principal.
                cancelarRegistro = emailTeclado.equalsIgnoreCase("cancelar");

                if (!cancelarRegistro) { // Validamos que ese email no esté ya registrado.
                    if (usuario1 != null && usuario1.usaEmail(emailTeclado)) emailLibre = false;
                    if (usuario2 != null && usuario2.usaEmail(emailTeclado)) emailLibre = false;
                    if (propietario1 != null && propietario1.usaEmail(emailTeclado)) emailLibre = false;
                    if (propietario2 != null && propietario2.usaEmail(emailTeclado)) emailLibre = false;
                    if (!emailLibre) IO.println("ERROR: email ya en uso. Prueba con otro.");
                }
            } while (!emailLibre && !cancelarRegistro);

            if (emailLibre && !cancelarRegistro) { // Pedimos los demás datos para completar el registro.

                nombreTeclado = IO.readln("Introduce tu nombre: ");
                telefonoTeclado = IO.readln("Introduce tu teléfono: ");

                do { // Pedimos al usuario su contraseña 2 veces.
                    claveTeclado1 = IO.readln("Crea tu contraseña: ");
                    claveTeclado2 = IO.readln("Repite tu contraseña: ");
                    if (!claveTeclado1.equals(claveTeclado2))
                        IO.println("ERROR: Las contraseñas no coinciden.");
                } while (!claveTeclado1.equals(claveTeclado2));

                if (tipoRegistro == 1) { // Creamos el nuevo usuario con los datos introducidos.
                    if (usuario1 != null)
                        usuario1 = new Usuario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                    else usuario2 = new Usuario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                }
                if (tipoRegistro == 2) { // Creamos el nuevo propietario con los datos introducidos.
                    if (propietario1 != null)
                        propietario1 = new Propietario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                    else propietario2 = new Propietario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                }
                IO.println("\n¡Registro completado con éxito!");
                Utils.pulsaTeclaContinuar();
            }
        }
    } while (opcionAdmin != 6);
}