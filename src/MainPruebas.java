import Modelos.Propietario;
import Modelos.Reserva;
import Modelos.Usuario;
import Modelos.Vivienda;
import jdk.jshell.execution.Util;

void main() {

    Propietario propietario1 = new Propietario("carmen", "carmen23", "1234", "640343232");
    Usuario usuario1 = new Usuario("Joaquin", "Joak10", "4321", "654909679");
    Vivienda vivienda1 = new Vivienda("Esparteria", "Jaen", "Calle Capitan Oviedo", 2, 70);

    IO.println(Vivienda.getViviendasCreadas());

    LocalDate fechaEntrada = LocalDate.now();

    Reserva reserva1 = new Reserva(30, fechaEntrada, 2, usuario1, vivienda1 );

    IO.println(reserva1.pintarReserva());

    int opcionMenu;

    do {

        IO.println("""
                MENU PROPIETARIO
                1. Ver vivienda
                2. Crear vivienda
                3. Editar vivienda
                4. Ver perfil
                5. Editar perfil
                6. Salir
                """);
        opcionMenu = Integer.parseInt(IO.readln("Introduzca la opcion deseada: "));

        switch (opcionMenu) {
            case 1:
                IO.println(propietario1.verVivienda());
                break;
            case 2:
                if (propietario1.crearVivienda("Piso amplio", "Torredonjimeno", "Calle, las Torres, 31", 4, 35)) IO.println("Vivienda creada con éxito");
                else IO.println("No se ha podido crear la vivienda");
                break;
            case 3:

                int opcionMenu2 = 0;

                do {
                IO.println("""
                        MENU DE EDITAR VIVIENDA
                        1. Cambiar nombre
                        2. Cambiar localidad
                        3. Cambiar direccion
                        4. Cambiar numero max de huespedes
                        5. cambiar precio por noche
                        6. Salir
                        """);
                opcionMenu2 = Integer.parseInt(IO.readln("Introduzca la opcion deseada: "));

                switch (opcionMenu2) { // Aqui vamos a tener que ver que propietario es, esto solo es para probar los metodos

                    case 1:
                        if (propietario1.cambiarNombreVivienda("Casa rural"))
                            IO.println("El nombre se ha cambiado con exito");

                        else IO.println("No se ha podido cambiar el nombre. Nombre introducido no valido");

                        break;
                    case 2:
                        if (propietario1.cambiarLocalidadVivienda("Valdepeñas"))
                            IO.println("La localidad se ha cambiado con exito");

                        else IO.println("No se ha podido cambiar la localidad. Localidad introducida no valida");
                        break;
                    case 3:
                        if (propietario1.cambiarDireccionVivienda("Avd Andalucía"))
                            IO.println("La dirección se ha cambiado con exito");

                        else IO.println("No se ha podido cambiar la dirección. Direccion introducida no valida");
                        break;
                    case 4:
                        if (propietario1.cambiarNumMaxHuespedesVivienda(8))
                            IO.println("El numero max de huespedes se ha cambiado con exito");

                        else IO.println("No se ha podido cambiar el numero max de huespedes. Numero introducido no valido");
                        break;
                    case 5:
                        if (propietario1.cambiarPrecioNocheVivienda(75))
                            IO.println("El precio se ha cambiado con exito");

                        else IO.println("No se ha podido cambiar el precio. Precio introducido no valido");
                        break;
                    case 6:
                        IO.println("Volviendo al menu de propietario");
                        break;
                    default:
                        IO.println("Opcion no valida");
                        break;
                }

                } while (opcionMenu2 != 6);

                break;

            case 4:
                IO.println(propietario1.pintaPropietario());
                break;

            case 5:

                int opcionMenu3 = 0;

                do {
                    IO.println("""
                        MENU DE EDITAR PERFIL PROPIETARIO
                        1. Cambiar nombre
                        2. Cambiar email
                        3. Cambiar clave
                        4. Cambiar telefono
                        5. Salir
                        """);
                    opcionMenu3 = Integer.parseInt(IO.readln("Introduzca la opcion deseada: "));

                    switch (opcionMenu3) { // Aqui vamos a tener que ver que propietario es, esto solo es para probar los metodos

                        case 1:
                            if (propietario1.cambiarNombre("Pepe"))
                                IO.println("El nombre se ha cambiado con exito");

                            else IO.println("No se ha podido cambiar el nombre. Nombre introducido no valido");

                            break;
                        case 2:
                            if (propietario1.cambiarEmail("Pepa24"))
                                IO.println("El email se ha cambiado con exito");

                            else IO.println("No se ha podido cambiar el email. Email no valido");
                            break;
                        case 3:
                            if (propietario1.cambiarClave("4321"))
                                IO.println("La clave se ha cambiado con exito");

                            else IO.println("No se ha podido cambiar la clave. Clave introducida no valida");
                            break;
                        case 4:
                            if (propietario1.cambiarTelefono("603749461"))
                                IO.println("El telefono se ha cambiado con exito");

                            else IO.println("No se ha podido cambiar el telefono. Telefono introducido no valido");
                            break;

                        default:
                            IO.println("Opcion no valida");
                            break;
                    }

                } while (opcionMenu3 != 5);
                break;

            case 6:
                break;

            default:
                break;
        }

    } while (opcionMenu != 6);





}