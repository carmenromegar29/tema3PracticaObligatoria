import Menus.Menus;
import Modelos.Propietario;
import Modelos.Usuario;
import Utils.Utils;

void main() {

    // DECLARACION DE VARIABLES
    int opcionMenuPrincipal = 0;
    boolean apagarPrograma = false;
    Usuario usuario1, usuario2, usuarioLogeado;
    Propietario propietario1, propietario2, propietarioLogeado;
    int tipoRegistro;

    do {
        Utils.limpiaPantalla();

        IO.println(Menus.mostrarMenuPrincipal());
        opcionMenuPrincipal = Integer.parseInt(IO.readln("Introduce la opcion deseada: "));

        Utils.limpiaPantalla();

        switch (opcionMenuPrincipal) {
            case 1: // Inicio de sesion
                break;

            case 2: // Registro

                do {

                    Utils.limpiaPantalla();

                    IO.println(Menus.menuSeleccionTipoRegistro());
                    tipoRegistro = Integer.parseInt(IO.readln("Elige el tipo que desee: "));

                    switch (tipoRegistro) {
                        case 1: // Usuario
                            break;
                        case 2: // Propietario
                            break;
                        case 3: // Salir
                            break;
                        default:
                            IO.println("Opcion no valida");
                            break;
                    }


                } while (tipoRegistro != 3);



                break;
            default:
                IO.println("Opcion no valida");
                break;
        }

        Utils.pulsaTeclaContinuar();

    } while (!apagarPrograma);
}