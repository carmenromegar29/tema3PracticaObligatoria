import Menus.Menus;
import Modelos.*;
import Utils.Utils;
import Validators.Validators;

void main() {

    // DECLARACIÓN DE VARIABLES
    int opcionMenuPrincipal = 0, opcionEditarUsuario = 0, opcionEditarPropietario = 0, tipoLogin, tipoRegistro,
            opcionUsuario = 0, opcionEditarVivienda = 0, opcionPropietario = 0, opcionAdmin = 0;
    Usuario usuario1 = null, usuario2 = null, usuarioLogeado = null;
    Propietario propietario1 = null, propietario2 = null, propietarioLogeado = null;
    Administrador administrador1 = null, administradorLogeado = null;
    Vivienda viviendaActual = null;
    Reserva reservaActual = null;
    String emailTeclado, nombreTeclado, claveTeclado1, claveTeclado2 = "", claveTecladoCambio, telefonoTeclado, confirmarCambio = "";
    boolean cambioCompletado = false, finRegistroVivienda = false;

    // Damos la opción de arrancar con valores de prueba.
    String inicioDePrueba = IO.readln("¿Quieres arrancar el programa con valores de prueba? (s/n): ");
    if (inicioDePrueba.equalsIgnoreCase("s")) {
        usuario1 = new Usuario("Pepe", "pepe@gmail.com", "pass", "555121212");
        propietario1 = new Propietario("Lola", "lola@gmail.com", "pass", "555343434");
        propietario2 = new Propietario("Juan", "juan@gmail.com", "pass", "123456789");
        propietario1.crearVivienda("Piso en Granada", "Granada", "Calle Las Torres, 31", 5, 40);
        propietario2.crearVivienda("Castillo imperial", "Granada", "C/ der la Piruleta", 12, 150);
        administrador1 = new Administrador("Carlos", "admin@gmail.com", "admin", "603749461");
        Reserva reserva1 = new Reserva(4, LocalDate.now(), 3, usuario1, propietario1.getVivienda());
        usuario1.setReserva1(reserva1);
        propietario1.getVivienda().setReserva1(reserva1);
    }

    // El administrador es creado por defecto cuando se arranca el programa
    administrador1 = new Administrador("Carlos", "admin@gmail.com", "admin", "603749461");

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
                if (administrador1 != null && administrador1.validarAcceso(emailTeclado, claveTeclado1)) {
                    administradorLogeado = administrador1;
                    tipoLogin = 3;
                }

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
                Utils.limpiaPantalla();

                // Variables para acceder fácilmente a las reservas del usuario.
                Reserva miReserva1 = usuarioLogeado.getReserva1(), miReserva2 = usuarioLogeado.getReserva2();

                switch (opcionUsuario) {

                    case 1: // Buscar un alojamiento
                        String localidadTeclado;
                        Vivienda alojamiento1 = null, alojamiento2 = null, viviendaSeleccionada = null;
                        Reserva reservaBuscada;

                        // Comprobamos si se pueden hacer más reservas.
                        if (miReserva1 != null && miReserva2 != null) {
                            IO.println("Número máximo de reservas alcanzado, no puedes hacer más.");
                        } else {
                            do { // Pedimos los datos para que el usuario busque alojamiento.
                                localidadTeclado = IO.readln("Introduce una ciudad para buscar o 'salir' para cancelar: ");

                                if (propietario1 != null && propietario1.tieneViviendaEn(localidadTeclado))
                                    alojamiento1 = propietario1.getVivienda();
                                if (propietario2 != null && propietario2.tieneViviendaEn(localidadTeclado))
                                    alojamiento2 = propietario2.getVivienda();
                                if (!localidadTeclado.equalsIgnoreCase("salir") && alojamiento1 == null && alojamiento2 == null)
                                    IO.println("No hay alojamientos en esa localidad");

                            } while (!localidadTeclado.equalsIgnoreCase("salir") && alojamiento1 == null && alojamiento2 == null);
                        }

                        if (alojamiento1 != null || alojamiento2 != null) { // Pedimos el resto de datos para la reserva.
                            int anioTeclado = Integer.parseInt(IO.readln("Introduce el año de entrada: "));
                            int mesTeclado = Integer.parseInt(IO.readln("Introduce el mes de entrada: "));
                            int diaTeclado = Integer.parseInt(IO.readln("Introduce el día de entrada: "));
                            LocalDate fechaEntrada = LocalDate.of(anioTeclado, mesTeclado, diaTeclado);
                            int nochesTeclado = Integer.parseInt(IO.readln("Introduce el número de noches: "));
                            int huespedesTeclado = Integer.parseInt(IO.readln("Introduce el número de huéspedes: "));

                            // Creamos la reserva para comparar la disponibilidad. Después le asociaremos la vivienda.
                            reservaBuscada = new Reserva(nochesTeclado, fechaEntrada, huespedesTeclado, usuarioLogeado);

                            // Mostramos los alojamientos disponibles y con espacio para los huéspedes.
                            IO.print(reservaBuscada.pintaAlojamientosDisponibles(alojamiento1, alojamiento2, nochesTeclado));
                            // Mostramos los alojamientos NO disponibles pero con espacio para los huéspedes.
                            IO.print(reservaBuscada.pintaAlojamientosNoDisponibles(alojamiento1, alojamiento2, nochesTeclado));
                            // Mostramos los alojamientos SIN espacio para los huéspedes.
                            IO.print(reservaBuscada.pintaAlojamientosSinEspacio(alojamiento1, alojamiento2, nochesTeclado));

                            // Si hay alojamientos disponibles, pedimos al usuario seleccionar cuál reserva.
                            if (alojamiento1.disponibleYCaben(reservaBuscada) || alojamiento2.disponibleYCaben(reservaBuscada)) {
                                String idTeclado;
                                do {
                                    idTeclado = IO.readln("\nIntroduce el ID del alojamiento que deseas" +
                                            " reservar, o 'salir' para cancelar: ");
                                    // Comparamos el id introducido con el de las viviendas de los propietarios.
                                    if (propietario1 != null && propietario1.viviendaTieneId(idTeclado)) {
                                        viviendaSeleccionada = propietario1.getVivienda();
                                    }
                                    if (propietario2 != null && propietario2.viviendaTieneId(idTeclado)) {
                                        viviendaSeleccionada = propietario2.getVivienda();
                                    }
                                } while (viviendaSeleccionada == null && !idTeclado.equalsIgnoreCase("salir"));
                            }

                            // Si el usuario ha completado la reserva...
                            if (viviendaSeleccionada != null) {
                                usuarioLogeado.completarReserva(reservaBuscada, viviendaSeleccionada);
                                IO.println("\n¡Reserva completada con éxito!");
                                IO.println(reservaBuscada.pintarReserva());
                            }
                        }
                        break;

                    case 2: // Ver mis reservas
                        if (miReserva1 == null && miReserva2 == null) {
                            IO.println("No tienes ninguna reserva actualmente.");
                        } else IO.println(usuarioLogeado.verReservas());
                        break;

                    case 3: // Cancelar una reserva
                        if (miReserva1 == null && miReserva2 == null) {
                            IO.println("No tienes ninguna reserva actualmente.");
                        } else {
                            IO.println(usuarioLogeado.verReservas());

                            String idTeclado;
                            boolean cancelacionCompletada = false;
                            do {
                                idTeclado = IO.readln("Introduce el ID de la reserva que deseas" +
                                        " cancelar, o 'salir' para volver al menú: ");

                                if ((miReserva1 != null && idTeclado.equals(String.valueOf(miReserva1.getID()))) ||
                                        (miReserva2 != null && idTeclado.equals(String.valueOf(miReserva2.getID())))) {

                                    String respuesta = IO.readln("¿Estás seguro de que quieres cancelar " +
                                            "la reserva? (s/n): ");
                                    if (respuesta.equalsIgnoreCase("s")) {
                                        usuarioLogeado.cancelarReserva(Integer.parseInt(idTeclado));
                                        if (propietario1 != null)
                                            propietario1.cancelarReserva(Integer.parseInt(idTeclado));
                                        if (propietario2 != null)
                                            propietario2.cancelarReserva(Integer.parseInt(idTeclado));
                                        cancelacionCompletada = true;
                                        IO.println("\n¡Reserva cancelada con éxito!");
                                    } else IO.println("\nOperación abortada.");
                                }
                            } while (!cancelacionCompletada && !idTeclado.equalsIgnoreCase("salir"));
                        }
                        break;

                    case 4: // Ver mi perfil
                        IO.println(usuarioLogeado.pintaUsuario());
                        break;

                    case 5: // Modificar mi perfil

                        do {

                            Utils.limpiaPantalla();
                            IO.println(Menus.mostrarEditarPerfil()); // Pintamos el menu para elegir la opcion que quiere editar
                            opcionEditarUsuario = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

                            Utils.limpiaPantalla();
                            cambioCompletado = false;

                            switch (opcionEditarUsuario) {
                                case 1: // Cambiar nombre usuario
                                    String nuevoNombreUsuario;
                                    do {
                                        nuevoNombreUsuario = IO.readln("Introduce el nuevo nombre o 'salir' para cancelar: ");
                                        if (nuevoNombreUsuario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String nombreAnterior = usuarioLogeado.getNombre();

                                            if (!usuarioLogeado.cambiarNombre(nuevoNombreUsuario)) {
                                                IO.println("El nombre no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Nombre anterior: %s
                                                        Nombre actual: %s
                                                        
                                                        """.formatted(nombreAnterior, nuevoNombreUsuario));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Nombre cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    usuarioLogeado.setNombre(nombreAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);
                                    break;

                                case 2: // Cambiar email usuario
                                    String nuevoEmailUsuario;
                                    do {
                                        nuevoEmailUsuario = IO.readln("Introduce el nuevo email o 'salir' para cancelar: ");
                                        if (nuevoEmailUsuario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String emailAnterior = usuarioLogeado.getEmail();

                                            if (!usuarioLogeado.cambiarEmail(nuevoEmailUsuario)) {
                                                IO.println("El email no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Email anterior: %s
                                                        Email actual: %s
                                                        
                                                        """.formatted(emailAnterior, nuevoEmailUsuario));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Email cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    usuarioLogeado.setEmail(emailAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;

                                case 3: // Cambiar telefono
                                    String nuevoTelefonoUsuario;
                                    do {
                                        nuevoTelefonoUsuario = IO.readln("Introduce el nuevo teléfono o 'salir' para cancelar: ");
                                        if (nuevoTelefonoUsuario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String telefonolAnterior = usuarioLogeado.getTelefono();

                                            if (!usuarioLogeado.cambiarTelefono(nuevoTelefonoUsuario)) {
                                                IO.println("El teléfono no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Teléfono anterior: %s
                                                        Teléfono actual: %s
                                                        
                                                        """.formatted(telefonolAnterior, nuevoTelefonoUsuario));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Teléfono cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    usuarioLogeado.setTelefono(telefonolAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;

                                case 4: // cambiar clave

                                    do {
                                        // Primero nos aseguramos de que el usuario logeado sepa su clave para evitar fallos de seguridad
                                        claveTecladoCambio = IO.readln("Introduzca su clave actual o 'salir' para cancelar: ");

                                        // Si la clave introducida no coincide con la clave del usuario se le vuelve
                                        // a pedir. Puede escribir salir para cancelar la operación

                                        if (claveTecladoCambio.equalsIgnoreCase("salir")) cambioCompletado = true;

                                        else if (!claveTecladoCambio.equals(usuarioLogeado.getClave())) {
                                            IO.println("La clave introducida no es correcta." +
                                                    " Vuelva a intentarlo o escriba 'salir' para cancelar: ");
                                        }

                                        // Si la clave es correcta se hace el resto de la lógica
                                        if (claveTecladoCambio.equals(usuarioLogeado.getClave())) {
                                            // Se pide dos veces la clave para confirmarla y también se le da la opción de salir
                                            do {
                                                claveTeclado1 = IO.readln("Introduzca su nueva clave o 'salir' para cancelar ");

                                                if (!claveTeclado1.equalsIgnoreCase("salir"))
                                                    claveTeclado2 = IO.readln("Repita la nueva clave: ");

                                                if (claveTeclado1.equalsIgnoreCase("salir")) cambioCompletado = true;
                                                if (!cambioCompletado && !claveTeclado1.equals(claveTeclado2))
                                                    IO.println("Las claves no coinciden. Vuelva a intentarlo");

                                            } while (!claveTeclado1.equals(claveTeclado2) && !claveTeclado1.equalsIgnoreCase("salir"));

                                            // En este punto sabemos que las claves coinciden
                                            // Ahora hacemos la logica de cambiar la clave

                                            if (!cambioCompletado) {

                                                // Hacemos la lógica de cambiar la clave
                                                String claveAnterior = usuarioLogeado.getClave();

                                                if (!usuarioLogeado.cambiarClave(claveTeclado1)) {
                                                    IO.println("La clave no es válida, vuelva a intentarlo");
                                                } else {
                                                    IO.println("""
                                                            Clave anterior: %s
                                                            Clave actual: %s
                                                            
                                                            """.formatted(claveAnterior, claveTeclado1));

                                                    do {
                                                        confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                        if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                            IO.println("Respuesta no válida");

                                                    } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                    if (confirmarCambio.equalsIgnoreCase("s")) {
                                                        IO.println("Clave cambiada con éxito");
                                                        IO.println("Su nueva clave es: " + claveTeclado1);
                                                    }

                                                    if (confirmarCambio.equalsIgnoreCase("n")) {
                                                        usuarioLogeado.setClave(claveAnterior);
                                                        IO.println("Cambio cancelado");
                                                    }
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;
                                case 5: // Salir
                                    break;
                                default:
                                    IO.println("Opcion no válida");
                                    break;

                            }

                            if (opcionEditarUsuario != 5) Utils.pulsaTeclaContinuar();

                        } while (opcionEditarUsuario != 5);

                        break;

                    case 6: // Cerrar sesión
                        IO.println("¡Hasta luego %s!".formatted(usuarioLogeado.getNombre()));
                        break;

                    default:
                        IO.println("Opción inválida.");
                        break;
                }

                Utils.pulsaTeclaContinuar();
            } while (opcionUsuario != 6);
        }

        // Acceso al menu de propietario.
        if (tipoLogin == 2) {
            do {
                Utils.limpiaPantalla();
                IO.println(Menus.mostrarMenuPropietario(propietarioLogeado.getNombre()));
                opcionPropietario = Integer.parseInt(IO.readln("Introduce la opción deseada: "));
                Utils.limpiaPantalla();

                // Variables para acceder fácilmente a la vivienda del propietario y sus reservas.
                Vivienda miVivienda = null;
                Reserva miReserva1 = null, miReserva2 = null;
                if (propietarioLogeado.getVivienda() != null) {
                    miVivienda = propietarioLogeado.getVivienda();
                    miReserva1 = miVivienda.getReserva1();
                    miReserva2 = miVivienda.getReserva2();
                }

                switch (opcionPropietario) {
                    case 1: // Añadir vivienda

                        if (propietarioLogeado.getVivienda() != null) {
                            IO.println("No es posible registrar otra vivienda porque se ha alcanzado el numero máximo" +
                                    " de viviendas registradas");
                            break;
                        }

                        IO.println("""
                                ╭────────────────────────────────────────────╮
                                              ♡ NUEVA VIVIENDA ♡
                                ╰────────────────────────────────────────────╯
                                """);

                        // Reinicializamos las variables
                        String nombreVivienda;
                        String localidadVivienda;
                        String direccionVivienda;
                        String respuestaTeclado;
                        int numMaxHuespedesVivienda = 0;
                        double precioNocheVivienda = 0;
                        finRegistroVivienda = false;

                        // Pedimos y validamos cada dato antes de pasarlo al constructor de crear vivienda

                        // Pedimos el nombre y lo validamos
                        do {
                            nombreVivienda = IO.readln("Introduzca el nombre de la vivienda o 'salir' para cancelar: ");

                            if (!Validators.esNombreValido(nombreVivienda))
                                IO.println("El nombre de la vivienda no es valido. Vuelva a intentarlo: ");

                            if (nombreVivienda.equalsIgnoreCase("salir")) finRegistroVivienda = true;

                        } while (!finRegistroVivienda && !Validators.esNombreValido(nombreVivienda));

                        // Si ha elegido poner fin al registro, vuelve al menu de propietario
                        if (finRegistroVivienda) break;


                        // Pedimos la localidad y la validamos
                        do {
                            localidadVivienda = IO.readln("Introduzca la localidad de la vivienda o 'salir' para cancelar: ");

                            if (!Validators.esLocalidadValida(localidadVivienda))
                                IO.println("La localidad de la vivienda no es valida. Vuelva a intentarlo: ");

                            if (localidadVivienda.equalsIgnoreCase("salir")) finRegistroVivienda = true;

                        } while (!finRegistroVivienda && !Validators.esLocalidadValida(localidadVivienda));

                        // Si ha elegido poner fin al registro, vuelve al menu de propietario
                        if (finRegistroVivienda) break;


                        // Pedimos la direccion y la validamos
                        do {
                            direccionVivienda = IO.readln("Introduzca la dirección de la vivienda o 'salir' para cancelar: ");

                            if (!Validators.esDireccionValida(direccionVivienda))
                                IO.println("La dirección de la vivienda no es valido. Vuelva a intentarlo: ");

                            if (direccionVivienda.equalsIgnoreCase("salir")) finRegistroVivienda = true;

                        } while (!finRegistroVivienda && !Validators.esDireccionValida(direccionVivienda));

                        // Si ha elegido poner fin al registro, vuelve al menu de propietario
                        if (finRegistroVivienda) break;


                        // Pedimos el número máximo de huéspedes y lo validamos
                        do {
                            respuestaTeclado = IO.readln("Introduzca el numero máximo de huéspedes de la vivienda o 'salir' para cancelar: ");

                            if (respuestaTeclado.equalsIgnoreCase("salir")) finRegistroVivienda = true;
                            else {
                                numMaxHuespedesVivienda = Integer.parseInt(respuestaTeclado);
                                if (!Validators.esNumMaxHuespedesValido(numMaxHuespedesVivienda))
                                    IO.println("El numero máximo de huéspedes no es valido. Vuelva a intentarlo: ");

                            }

                        } while (!finRegistroVivienda && !Validators.esNumMaxHuespedesValido(numMaxHuespedesVivienda));

                        // Si ha elegido poner fin al registro, vuelve al menu de propietario
                        if (finRegistroVivienda) break;


                        // Pedimos el precio por noche y lo validamos
                        do {
                            respuestaTeclado = IO.readln("Introduzca el precio por noche de la vivienda o 'salir' para cancelar: ");

                            if (respuestaTeclado.equalsIgnoreCase("salir")) finRegistroVivienda = true;
                            else {
                                precioNocheVivienda = Double.parseDouble(respuestaTeclado);
                                if (!Validators.esPrecioValido(precioNocheVivienda))
                                    IO.println("El precio por noche no es valido. Vuelva a intentarlo: ");

                            }

                        } while (!finRegistroVivienda && !Validators.esPrecioValido(precioNocheVivienda));

                        // Si ha elegido poner fin al registro, vuelve al menu de propietario
                        if (finRegistroVivienda) break;


                        // Una vez tenemos todos los datos validados, mostramos un resumen de la
                        IO.println("""
                                ╭──────────────────────────────────────────────────╮
                                             ♡ RESUMEN DE TU VIVIENDA ♡
                                ╰──────────────────────────────────────────────────╯
                                ┌─────────────────┬────────────────────────────────┐
                                │ ♡ Nombre        │ %-30s │
                                │ ♡ Localidad     │ %-30s │
                                │ ♡ Dirección     │ %-30s │
                                │ ♡ Huéspedes     │ %-30d │
                                │ ♡ Precio noche  │ %-30s │
                                ╰─────────────────────── ୨୧ ───────────────────────╯
                                """.formatted(
                                nombreVivienda,
                                localidadVivienda,
                                direccionVivienda,
                                numMaxHuespedesVivienda,
                                String.format("%.2f €", precioNocheVivienda)));

                        // Pedimos confirmacion para crear la vivienda
                        respuestaTeclado = IO.readln("♡ ¿Guardar vivienda? (s/n): ");

                        // Si la respuesta es si, se llama al metodo de crear una vivienda y si no se cancela la operacion
                        // y vuelve al menu de usuario

                        if (respuestaTeclado.equalsIgnoreCase("s")) {
                            propietarioLogeado.crearVivienda(nombreVivienda, localidadVivienda, direccionVivienda, numMaxHuespedesVivienda, precioNocheVivienda);
                            IO.println("♡ Vivienda creada correctamente ♡");

                        } else IO.println("♡ Creación cancelada ♡");


                        break;
                    case 2: // Ver mi vivienda y reservas
                        if (miVivienda == null) { // Vivienda todavía no creada.
                            IO.println("Debes crear tu vivienda primero.");
                        } else {
                            IO.println(propietarioLogeado.verVivienda());
                            if (miReserva1 != null) IO.println(miReserva1.muestraReserva());
                            if (miReserva2 != null) IO.println(miReserva2.muestraReserva());
                        }
                        break;

                    case 3: // Editar mi vivienda
                        if (miVivienda == null) { // Vivienda todavía no creada.
                            IO.println("Debes crear tu vivienda primero.");
                            break;
                        }

                        do {

                            Utils.limpiaPantalla();
                            IO.println(Menus.mostrarEditarVivienda()); // Pintamos el menu para elegir la opcion que quiere editar
                            opcionEditarVivienda = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

                            Utils.limpiaPantalla();
                            cambioCompletado = false;

                            switch (opcionEditarVivienda) {
                                case 1: // Cambiar nombre de la vivienda
                                    String nuevoNombreVivienda;
                                    do {
                                        nuevoNombreVivienda = IO.readln("Introduce el nuevo nombre o 'salir' para cancelar: ");
                                        if (nuevoNombreVivienda.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String nombreAnterior = propietarioLogeado.getVivienda().getNombre();

                                            if (!propietarioLogeado.cambiarNombreVivienda(nuevoNombreVivienda)) {
                                                IO.println("El nombre no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Nombre anterior: %s
                                                        Nombre actual: %s
                                                        
                                                        """.formatted(nombreAnterior, nuevoNombreVivienda));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Nombre cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    propietarioLogeado.getVivienda().setNombre(nombreAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);
                                    break;

                                case 2: // Cambiar la localidad de la vivienda
                                    String nuevaLocalidadVivienda;
                                    do {
                                        nuevaLocalidadVivienda = IO.readln("Introduce la nueva localidad o 'salir' para cancelar: ");
                                        if (nuevaLocalidadVivienda.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String localidadAnterior = propietarioLogeado.getVivienda().getLocalidad();

                                            if (!propietarioLogeado.cambiarLocalidadVivienda(nuevaLocalidadVivienda)) {
                                                IO.println("La localidad no es válida, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Localidad anterior: %s
                                                        Localidad actual: %s
                                                        
                                                        """.formatted(localidadAnterior, nuevaLocalidadVivienda));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Email cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    propietarioLogeado.getVivienda().setLocalidad(localidadAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;

                                case 3: // Cambiar dirección
                                    String nuevaDireccionVivienda;
                                    do {
                                        nuevaDireccionVivienda = IO.readln("Introduce la nueva direccion o 'salir' para cancelar: ");
                                        if (nuevaDireccionVivienda.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String direccionAnterior = propietarioLogeado.getVivienda().getDireccion();

                                            if (!propietarioLogeado.cambiarDireccionVivienda(nuevaDireccionVivienda)) {
                                                IO.println("La direccion no es válida, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Direccion anterior: %s
                                                        Direccion actual: %s
                                                        
                                                        """.formatted(direccionAnterior, nuevaDireccionVivienda));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Direccion cambiada con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    propietarioLogeado.getVivienda().setDireccion(direccionAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;

                                case 4: // Cambiar número máximo de huéspedes

                                    int nuevoNumeroMaxHuespedes;
                                    String respuestaUsuario;
                                    do {
                                        respuestaUsuario = IO.readln("Introduce el nuevo numero maximo de huespedes o 'salir' para cancelar: ");
                                        if (respuestaUsuario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            nuevoNumeroMaxHuespedes = Integer.parseInt(respuestaUsuario);

                                            int numMaxHuespedesAnterior = propietarioLogeado.getVivienda().getMaxHuespedes();

                                            if (!propietarioLogeado.cambiarNumMaxHuespedesVivienda(nuevoNumeroMaxHuespedes)) {
                                                IO.println("El numero de huespedes no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Numero de huespedes anterior: %s
                                                        Numero de huespedes actual: %s
                                                        
                                                        """.formatted(numMaxHuespedesAnterior, nuevoNumeroMaxHuespedes));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Numero maximo de huespedes cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    propietarioLogeado.getVivienda().setMaxHuespedes(numMaxHuespedesAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;
                                case 5: // Cambiar precio por noche
                                    double nuevoPrecioNoche;

                                    do {
                                        respuestaUsuario = IO.readln("Introduce el nuevo precio por noche o 'salir' para cancelar: ");
                                        if (respuestaUsuario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            nuevoPrecioNoche = Double.parseDouble(respuestaUsuario);

                                            double precioNocheAnterior = propietarioLogeado.getVivienda().getPrecioNoche();

                                            if (!propietarioLogeado.cambiarPrecioNocheVivienda(nuevoPrecioNoche)) {
                                                IO.println("El precio no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Precio anterior: %s
                                                        Precio actual: %s
                                                        
                                                        """.formatted(precioNocheAnterior, nuevoPrecioNoche));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Precio por noche cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    propietarioLogeado.getVivienda().setPrecioNoche(precioNocheAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);
                                    break;

                                case 6: // Salir
                                    break;

                                default:
                                    IO.println("Opcion no válida");
                                    break;

                            }

                            if (opcionEditarVivienda != 6) Utils.pulsaTeclaContinuar();

                        } while (opcionEditarVivienda != 6);


                        break;

                    case 4: // Establecer un periodo de no disponibilidad para mi vivienda

                        if (miVivienda == null) { // Vivienda todavía no creada.
                            IO.println("Debes crear tu vivienda primero.");

                        } else if (miVivienda.reservasAgotadas()) { // Las dos reservas están ocupadas.
                            IO.println("Número máximo de reservas alcanzado, no se puede establecer el periodo de no disponibilidad.");

                        } else {
                            // Pedimos los datos para establecer un periodo de no disponibilidad
                            int anioTeclado = Integer.parseInt(IO.readln("Introduce el año de inicio: "));
                            int mesTeclado = Integer.parseInt(IO.readln("Introduce el mes de inicio: "));
                            int diaTeclado = Integer.parseInt(IO.readln("Introduce el día de inicio: "));
                            LocalDate fechaEntrada = LocalDate.of(anioTeclado, mesTeclado, diaTeclado);
                            int nochesTeclado = Integer.parseInt(IO.readln("Introduce el número de noches: "));
                            Reserva periodoNoDisponibilidad = new Reserva(nochesTeclado, fechaEntrada, miVivienda);

                            // Establecemos el periodo de no disponibilidad
                            if (propietarioLogeado.establecerPeriodoNoDisponibilidad(nochesTeclado, fechaEntrada)) {
                                IO.println("\nPeriodo de no disponibilidad establecido con éxito:");
                                IO.println(periodoNoDisponibilidad.pintarReserva());
                            } else IO.println("\nERROR: el periodo introducido se solapa con una reserva actual.");
                        }
                        break;

                    case 5: // Ver mi perfil
                        IO.println(propietarioLogeado.pintaPropietario());
                        break;

                    case 6: // Modificar mi perfil

                        do {

                            Utils.limpiaPantalla();
                            IO.println(Menus.mostrarEditarPerfil()); // Pintamos el menu para elegir la opcion que quiere editar
                            opcionEditarPropietario = Integer.parseInt(IO.readln("Introduce la opción deseada: "));

                            Utils.limpiaPantalla();
                            cambioCompletado = false;

                            switch (opcionEditarPropietario) {
                                case 1: // Cambiar nombre usuario
                                    String nuevoNombrePropietario;
                                    do {
                                        nuevoNombrePropietario = IO.readln("Introduce el nuevo nombre o 'salir' para cancelar: ");
                                        if (nuevoNombrePropietario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String nombreAnterior = propietarioLogeado.getNombre();

                                            if (!propietarioLogeado.cambiarNombre(nuevoNombrePropietario)) {
                                                IO.println("El nombre no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Nombre anterior: %s
                                                        Nombre actual: %s
                                                        
                                                        """.formatted(nombreAnterior, nuevoNombrePropietario));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Nombre cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    usuarioLogeado.setNombre(nombreAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);
                                    break;

                                case 2: // Cambiar email usuario
                                    String nuevoEmailPropietario;
                                    do {
                                        nuevoEmailPropietario = IO.readln("Introduce el nuevo email o 'salir' para cancelar: ");
                                        if (nuevoEmailPropietario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String emailAnterior = propietarioLogeado.getEmail();

                                            if (!propietarioLogeado.cambiarEmail(nuevoEmailPropietario)) {
                                                IO.println("El email no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Email anterior: %s
                                                        Email actual: %s
                                                        
                                                        """.formatted(emailAnterior, nuevoEmailPropietario));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Email cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    propietarioLogeado.setEmail(emailAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;

                                case 3: // Cambiar telefono
                                    String nuevoTelefonoPropietario;
                                    do {
                                        nuevoTelefonoPropietario = IO.readln("Introduce el nuevo teléfono o 'salir' para cancelar: ");
                                        if (nuevoTelefonoPropietario.equalsIgnoreCase("salir")) cambioCompletado = true;
                                        else {
                                            String telefonoAnterior = propietarioLogeado.getTelefono();

                                            if (!propietarioLogeado.cambiarTelefono(nuevoTelefonoPropietario)) {
                                                IO.println("El teléfono no es válido, vuelva a intentarlo");
                                            } else {
                                                IO.println("""
                                                        Teléfono anterior: %s
                                                        Teléfono actual: %s
                                                        
                                                        """.formatted(telefonoAnterior, nuevoTelefonoPropietario));

                                                do {
                                                    confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                    if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                        IO.println("Respuesta no válida");

                                                } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                if (confirmarCambio.equalsIgnoreCase("s")) {
                                                    IO.println("Teléfono cambiado con éxito");
                                                }

                                                if (confirmarCambio.equalsIgnoreCase("n")) {
                                                    propietarioLogeado.setTelefono(telefonoAnterior);
                                                    IO.println("Cambio cancelado");
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;

                                case 4: // cambiar clave

                                    do {
                                        // Primero nos aseguramos de que el propietario logeado sepa su clave para evitar fallos de seguridad
                                        claveTecladoCambio = IO.readln("Introduzca su clave actual o 'salir' para cancelar: ");

                                        // Si la clave introducida no coincide con la clave del propietario se le vuelve
                                        // a pedir. Puede escribir salir para cancelar la operación

                                        if (claveTecladoCambio.equalsIgnoreCase("salir")) cambioCompletado = true;

                                        else if (!claveTecladoCambio.equals(propietarioLogeado.getClave())) {
                                            IO.println("La clave introducida no es correcta." +
                                                    " Vuelva a intentarlo o escriba 'salir' para cancelar: ");
                                            IO.println("");
                                        }

                                        // Si la clave es correcta se hace el resto de la lógica
                                        if (claveTecladoCambio.equals(propietarioLogeado.getClave())) {
                                            // Se pide dos veces la clave para confirmarla y también se le da la opción de salir
                                            do {
                                                claveTeclado1 = IO.readln("Introduzca su nueva clave o 'salir' para cancelar ");

                                                if (!claveTeclado1.equalsIgnoreCase("salir"))
                                                    claveTeclado2 = IO.readln("Repita la nueva clave: ");

                                                if (claveTeclado1.equalsIgnoreCase("salir")) cambioCompletado = true;
                                                if (!cambioCompletado && !claveTeclado1.equals(claveTeclado2))
                                                    IO.println("Las claves no coinciden. Vuelva a intentarlo");

                                            } while (!claveTeclado1.equals(claveTeclado2) && !claveTeclado1.equalsIgnoreCase("salir"));

                                            // En este punto sabemos que las claves coinciden

                                            if (!cambioCompletado) {

                                                // Hacemos la lógica de cambiar la clave
                                                String claveAnterior = propietarioLogeado.getClave();

                                                if (!propietarioLogeado.cambiarClave(claveTeclado1)) {
                                                    IO.println("La clave no es válida, vuelva a intentarlo");
                                                } else {
                                                    IO.println("""
                                                            Clave anterior: %s
                                                            Clave actual: %s
                                                            
                                                            """.formatted(claveAnterior, claveTeclado1));

                                                    do {
                                                        confirmarCambio = IO.readln("¿Está seguro de que quiere realizar el cambio? (s/n) ");

                                                        if (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"))
                                                            IO.println("Respuesta no válida");

                                                    } while (!confirmarCambio.equalsIgnoreCase("s") && !confirmarCambio.equalsIgnoreCase("n"));

                                                    if (confirmarCambio.equalsIgnoreCase("s")) {
                                                        IO.println("Clave cambiada con éxito");
                                                        IO.println("Su nueva clave es: " + claveTeclado1);
                                                    }

                                                    if (confirmarCambio.equalsIgnoreCase("n")) {
                                                        propietarioLogeado.setClave(claveAnterior);
                                                        IO.println("Cambio cancelado");
                                                    }
                                                }

                                                cambioCompletado = true;
                                            }
                                        }

                                    } while (!cambioCompletado);

                                    break;

                                case 5: // Salir
                                    break;

                                default:
                                    IO.println("Opcion no válida");
                                    break;

                            }

                            if (opcionEditarPropietario != 5) Utils.pulsaTeclaContinuar();

                        } while (opcionEditarPropietario != 5);

                        break;

                    case 7:
                        IO.println("¡Hasta luego %s!".formatted(propietarioLogeado.getNombre()));
                        break;

                    default:
                        IO.println("Opción inválida.");
                        break;
                }

                Utils.pulsaTeclaContinuar();

            } while (opcionPropietario != 7);
        }

        // Acceso al menu de administrador.
        if (tipoLogin == 3) {
            do {
                Utils.limpiaPantalla();
                IO.println(Menus.mostrarMenuAdministrador(administradorLogeado.getNombre()));
                opcionAdmin = Integer.parseInt(IO.readln("Introduce la opción deseada: "));
                Utils.limpiaPantalla();

                switch (opcionAdmin) {
                    case 1: // Ver todas las viviendas en alquiler

                        // Una vivienda existe solo si existe su propietario y ésta no es null
                        boolean existeVivienda1 = propietario1 != null && propietario1.getVivienda() != null;
                        boolean existeVivienda2 = propietario2 != null && propietario2.getVivienda() != null;

                        // Comprobamos que existe algún propietario, si no existe mostramos esa info
                        if (propietario1 == null && propietario2 == null) {
                            IO.println("No hay propietarios ni viviendas registradas");

                            // Ahora comprobamos que haya alguna vivienda registrada, si no hay ninguna mostramos esa info
                        } else if (!existeVivienda1 && !existeVivienda2) {
                            IO.println("No hay viviendas registradas");

                            // Si existe alguna vivienda la pintamos
                        } else {
                            if (existeVivienda1) {
                                IO.println("""
                                        ===== VIVIENDA #%-2d =====
                                        Propietario #%-2d: %-25s
                                        """.formatted(propietario1.getVivienda().getIdentificador(),
                                        propietario1.getIdentificador(), propietario1.getNombre()));

                                IO.println(propietario1.verVivienda());
                            }
                            if (existeVivienda2) {
                                IO.println("""
                                        ===== VIVIENDA #%-2d =====
                                        Propietario #%-2d: %-25s
                                        """.formatted(propietario2.getVivienda().getIdentificador(),
                                        propietario2.getIdentificador(), propietario2.getNombre()));

                                IO.println(propietario2.verVivienda());
                            }
                        }

                        break;

                    case 2: // Ver todos los usuarios del sistema
                        if (propietario1 == null && propietario2 == null && usuario1 == null && usuario2 == null) {
                            IO.println("No hay usuarios registrados");
                        } else {
                            if (propietario1 != null) {
                                IO.println("""
                                        +-------------------------------------------------------+
                                        |                ♡  PROPIETARIO #%-2d  ♡                  |
                                        %s
                                        """.formatted(propietario1.getIdentificador(), propietario1.pintaPropietarioAdmin()));
                            }
                            if (propietario2 != null) {
                                IO.println("""
                                        +-------------------------------------------------------+
                                        |                ♡  PROPIETARIO #%-2d  ♡                  |
                                        %s
                                        """.formatted(propietario2.getIdentificador(), propietario2.pintaPropietarioAdmin()));
                            }
                            if (usuario1 != null) {
                                IO.println("""
                                        +-------------------------------------------------------+
                                        |                   ♡  USUARIO #%-2d  ♡                   |
                                        %s
                                        """.formatted(usuario1.getIdentificador(), usuario1.pintaUsuarioAdmin()));
                            }
                            if (usuario2 != null) {
                                IO.println("""
                                        +-------------------------------------------------------+
                                        |                   ♡  USUARIO #%-2d  ♡                   |
                                        %s
                                        """.formatted(usuario2.getIdentificador(), usuario2.pintaUsuarioAdmin()));
                            }

                        }
                        break;

                    case 3: // Ver todas las reservas de viviendas
                        IO.println(administradorLogeado.pintaReservasExistentes(propietario1, propietario2));
                        break;

                    case 4: // Cancelar una reserva
                        IO.println(administradorLogeado.pintaReservasExistentes(propietario1, propietario2));

                        if (administradorLogeado.existenReservas(propietario1, propietario2)) {

                            Reserva reservaEcontrada1 = null, reservaEcontrada2 = null, reservaEcontrada3 = null, reservaEcontrada4 = null;
                            if (propietario1 != null && propietario1.getVivienda() != null) {
                                reservaEcontrada1 = propietario1.getVivienda().getReserva1();
                                reservaEcontrada2 = propietario1.getVivienda().getReserva2();
                            }
                            if (propietario2 != null && propietario2.getVivienda() != null) {
                                reservaEcontrada3 = propietario2.getVivienda().getReserva1();
                                reservaEcontrada4 = propietario2.getVivienda().getReserva2();
                            }

                            String idTeclado;
                            boolean cancelacionCompletada = false;
                            do {
                                idTeclado = IO.readln("Introduce el ID de la reserva que deseas" +
                                        " cancelar, o 'salir' para volver al menú: ");

                                if ((reservaEcontrada1 != null && idTeclado.equals(String.valueOf(reservaEcontrada1.getID()))) ||
                                        (reservaEcontrada2 != null && idTeclado.equals(String.valueOf(reservaEcontrada2.getID()))) ||
                                        (reservaEcontrada3 != null && idTeclado.equals(String.valueOf(reservaEcontrada3.getID()))) ||
                                        (reservaEcontrada4 != null && idTeclado.equals(String.valueOf(reservaEcontrada4.getID())))) {

                                    String respuesta = IO.readln("¿Estás seguro de que quieres cancelar " +
                                            "la reserva? (s/n): ");
                                    if (respuesta.equalsIgnoreCase("s")) {
                                        if (usuario1 != null)
                                            usuario1.cancelarReserva(Integer.parseInt(idTeclado));
                                        if (usuario2 != null)
                                            usuario2.cancelarReserva(Integer.parseInt(idTeclado));
                                        if (propietario1 != null)
                                            propietario1.cancelarReserva(Integer.parseInt(idTeclado));
                                        if (propietario2 != null)
                                            propietario2.cancelarReserva(Integer.parseInt(idTeclado));
                                        cancelacionCompletada = true;
                                        IO.println("\n¡Reserva cancelada con éxito!");
                                    } else IO.println("\nOperación abortada.");
                                }
                            } while (!cancelacionCompletada && !idTeclado.equalsIgnoreCase("salir"));
                        }
                        break;

                    case 5: // Cerrar sesión
                        IO.println("¡Hasta luego %s!".formatted(administradorLogeado.getNombre()));

                        break;

                    case 6: //
                        IO.println("Apagando el programa...");
                        break;

                    default:
                        IO.println("Opción inválida.");

                        break;
                }

                if (opcionAdmin != 6) Utils.pulsaTeclaContinuar();

            } while (opcionAdmin != 5 && opcionAdmin != 6);
        }

        // Comienzo del registro de usuario o propietario.
        if (tipoRegistro == 1 || tipoRegistro == 2) {
            // Variables del registro.
            boolean cancelarRegistro;
            boolean emailLibre;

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
                    if (usuario1 == null)
                        usuario1 = new Usuario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                    else usuario2 = new Usuario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                }
                if (tipoRegistro == 2) { // Creamos el nuevo propietario con los datos introducidos.
                    if (propietario1 == null)
                        propietario1 = new Propietario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                    else propietario2 = new Propietario(nombreTeclado, emailTeclado, claveTeclado1, telefonoTeclado);
                }
                IO.println("\n¡Registro completado con éxito!");
                Utils.pulsaTeclaContinuar();
            }
        }
    } while (opcionAdmin != 6);
}