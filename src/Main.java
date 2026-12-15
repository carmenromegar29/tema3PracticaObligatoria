import Menus.Menus;
import Modelos.Propietario;
import Modelos.Reserva;
import Modelos.Usuario;
import Modelos.Vivienda;
import Utils.Utils;
import Validators.Validators;

void main() {

   // DECLARACIÓN DE VARIABLES
   int opcionMenuPrincipal = 0, opcionEditarUsuario = 0, opcionEditarPropietario = 0, tipoLogin, tipoRegistro, opcionUsuario = 0, opcionPropietario = 0, opcionAdmin = 0;
   Usuario usuario1 = null, usuario2 = null, usuarioLogeado = null;
   Propietario propietario1 = null, propietario2 = null, propietarioLogeado = null;
   Vivienda viviendaActual = null;
   Reserva reservaActual = null;
   String emailTeclado, nombreTeclado, claveTeclado1, claveTeclado2 = "", claveTecladoCambio, telefonoTeclado, confirmarCambio = "";
   final String EMAIL_ADMIN = "admin", CLAVE_ADMIN = "admin";
   boolean cambioCompletado = false, finRegistroVivienda = false;

   // Damos la opción de arrancar con valores de prueba.
   String inicioDePrueba = IO.readln("¿Quieres arrancar el programa con valores de prueba? (s/n): ");
   if (inicioDePrueba.equalsIgnoreCase("s")) {
      usuario1 = new Usuario("Pepe", "pepe@gmail.com", "pass", "555121212");
      propietario1 = new Propietario("Lola", "lola@gmail.com", "pass", "555343434");
      propietario2 = new Propietario("Juan", "juan@gmail.com", "pass", "123456789");
      propietario1.crearVivienda("Piso en Granada", "Granada", "Calle Las Torres, 31", 5, 40);
      propietario2.crearVivienda("Castillo imperial", "Granada", "C/ der la Piruleta", 12, 150);
      Reserva reserva1 = new Reserva(4, LocalDate.now(), 3, usuario1, propietario1.getVivienda());
      usuario1.setReserva1(reserva1);
      propietario1.getVivienda().setReserva1(reserva1);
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
            Utils.limpiaPantalla();

                // Variables para acceder fácilmente a las reservas del usuario.
                Reserva miReserva1 = usuarioLogeado.getReserva1(), miReserva2 = usuarioLogeado.getReserva2();

                switch (opcionUsuario) {

                    case 1: // Buscar un alojamiento
                        boolean busquedaTerminada = false, reservaCompletada = false;;
                        String localidadTeclado = "";

                        if (miReserva1 != null && miReserva2 != null) {
                            IO.println("Número máximo de reservas alcanzado, no puedes hacer más.");
                            busquedaTerminada = true;
                        }

                  // Iniciamos el bucle de búsqueda de alojamiento y las variables necesarias.
                  while (!localidadTeclado.equalsIgnoreCase("salir") && !busquedaTerminada) {
                     Vivienda alojamiento1 = null;
                     Vivienda alojamiento2 = null;
                     Vivienda seleccionada = null;
                     Reserva busqueda = null, completada = null;
                     boolean hayAlojamiento1 = false, hayAlojamiento2 = false, libre1 = false, libre2 = false;

                     // Pedimos los datos para que el usuario busque alojamiento.
                     localidadTeclado = IO.readln("Introduce una ciudad para buscar o 'salir' para cancelar: ");

                     // Si no hay alojamientos en esa ciudad, lo decimos y detenemos la búsqueda.
                     if (propietario1 != null && propietario1.tieneViviendaEn(localidadTeclado)) {
                        hayAlojamiento1 = true;
                        alojamiento1 = propietario1.getVivienda();
                     }
                     if (propietario2 != null && propietario2.tieneViviendaEn(localidadTeclado)) {
                        hayAlojamiento2 = true;
                        alojamiento2 = propietario2.getVivienda();
                     }
                     if (!hayAlojamiento1 && !hayAlojamiento2 && !localidadTeclado.equalsIgnoreCase("salir")) {
                        IO.println("No hay alojamientos en esa localidad");
                     } else if (!localidadTeclado.equalsIgnoreCase("salir")) { // Pedimos el resto de datos para la reserva.
                        busquedaTerminada = true;
                        int anioTeclado = Integer.parseInt(IO.readln("Introduce el año de entrada: "));
                        int mesTeclado = Integer.parseInt(IO.readln("Introduce el mes de entrada: "));
                        int diaTeclado = Integer.parseInt(IO.readln("Introduce el día de entrada: "));
                        LocalDate fechaEntrada = LocalDate.of(anioTeclado, mesTeclado, diaTeclado);
                        int nochesTeclado = Integer.parseInt(IO.readln("Introduce el número de noches: "));
                        int huespedesTeclado = Integer.parseInt(IO.readln("Introduce el número de huéspedes: "));

                        // Creamos la reserva temporal para comparar la disponibilidad.
                        busqueda = new Reserva(nochesTeclado, fechaEntrada, huespedesTeclado, usuarioLogeado);

                        // Validamos si los alojamientos encontrados están disponibles y tienen espacio suficiente.
                        if ((hayAlojamiento1 && alojamiento1.disponibleYCaben(busqueda)) ||
                                (hayAlojamiento2 && alojamiento2.disponibleYCaben(busqueda))) {
                           // Mostramos los alojamientos disponibles y con espacio para los huéspedes.
                           IO.println("\nHemos encontrado los siguientes alojamientos con disponibilidad:");
                           if (hayAlojamiento1 && alojamiento1.disponibleYCaben(busqueda)) {
                              libre1 = true;
                              IO.println(alojamiento1.pintaViviendaUsuario(nochesTeclado));
                           }
                           if (hayAlojamiento2 && alojamiento2.disponibleYCaben(busqueda)) {
                              libre2 = true;
                              IO.println(alojamiento2.pintaViviendaUsuario(nochesTeclado));
                           }
                        } else IO.println("\nNo hay alojamientos con disponibilidad en esas fechas.");

                        // Mostramos los alojamientos NO disponibles pero con espacio para los huéspedes.
                        if ((hayAlojamiento1 && alojamiento1.noDisponiblePeroCaben(busqueda)) ||
                                (hayAlojamiento2 && alojamiento2.noDisponiblePeroCaben(busqueda))) {
                           IO.println("\nAlojamientos sin disponibilidad en esas fechas:");
                           if (hayAlojamiento1 && alojamiento1.noDisponiblePeroCaben(busqueda)) {
                              IO.println(alojamiento1.pintaViviendaUsuario(nochesTeclado));
                           }
                           if (hayAlojamiento2 && alojamiento2.noDisponiblePeroCaben(busqueda)) {
                              IO.println(alojamiento2.pintaViviendaUsuario(nochesTeclado));
                           }
                        }

                        // Mostramos los alojamientos SIN espacio para los huéspedes.
                        if ((hayAlojamiento1 && !alojamiento1.cabenHuespedes(busqueda)) ||
                                (hayAlojamiento2 && !alojamiento2.cabenHuespedes(busqueda))) {
                           IO.println("\nAlojamientos para menos huéspedes de los que buscas:");
                           if (hayAlojamiento1 && !alojamiento1.cabenHuespedes(busqueda)) {
                              IO.println(alojamiento1.pintaViviendaUsuario(nochesTeclado));
                           }
                           if (hayAlojamiento2 && !alojamiento2.cabenHuespedes(busqueda)) {
                              IO.println(alojamiento2.pintaViviendaUsuario(nochesTeclado));
                           }
                        }

                        // Si hay alojamientos disponibles, pedimos al usuario seleccionar cuál reserva.
                        if (libre1 || libre2) {
                           String idTeclado;
                           do {
                              idTeclado = IO.readln("Introduce el ID del alojamiento que deseas" +
                                      " reservar, o 'salir' para cancelar: ");

                              if (libre1 && idTeclado.equals(String.valueOf(alojamiento1.getIdentificador()))) {
                                 completada = new Reserva(busqueda, alojamiento1);
                                 seleccionada = alojamiento1;
                                 reservaCompletada = true;
                              }
                              if (libre2 && idTeclado.equals(String.valueOf(alojamiento2.getIdentificador()))) {
                                 completada = new Reserva(busqueda, alojamiento2);
                                 seleccionada = alojamiento2;
                                 reservaCompletada = true;
                              }
                           } while (!reservaCompletada && !idTeclado.equalsIgnoreCase("salir"));
                        }

                                // Si el usuario ha completado la reserva...
                                if (reservaCompletada) {
                                    // La guardamos en el usuario
                                    if (miReserva1 == null) usuarioLogeado.setReserva1(completada);
                                    else usuarioLogeado.setReserva2(completada);
                                    // Y en la vivienda.
                                    if (seleccionada.getReserva1() == null) seleccionada.setReserva1(completada);
                                    else seleccionada.setReserva2(completada);

                           IO.println("\n¡Reserva completada con éxito!");
                           IO.println(completada.pintarReserva());
                        }
                     }
                  }
                  break;

                    case 2: // Ver mis reservas
                        if (miReserva1 == null && miReserva2 == null) {
                            IO.println("Todavía no has hecho ninguna reserva.");
                        } else IO.println(usuarioLogeado.verReservas());
                        break;

                    case 3: // todo Cancelar una reserva
                        if (miReserva1 == null && miReserva2 == null) {
                            IO.println("Todavía no has hecho ninguna reserva.");
                        } else {
                            IO.println(usuarioLogeado.verReservas());

                            boolean cancelacionSeleccionada = false;
                            String idTeclado;
                            Reserva reservaACancelar = null;
                            int numReserva = 0;
                            do {
                                idTeclado = IO.readln("Introduce el ID de la reserva que deseas" +
                                  " cancelar, o 'salir' para volver al menú: ");

                                if (miReserva1 != null && idTeclado.equals(String.valueOf(miReserva1.getID()))) {
                                    reservaACancelar = miReserva1;
                                    numReserva = 1;
                                    cancelacionSeleccionada = true;
                                }
                                if (miReserva2 != null && idTeclado.equals(String.valueOf(miReserva2.getID()))) {
                                    reservaACancelar = miReserva2;
                                    numReserva = 2;
                                    cancelacionSeleccionada = true;
                                }
                            } while (!cancelacionSeleccionada && !idTeclado.equalsIgnoreCase("salir"));

                            // Pedimos confirmación para cancelar la reserva.
                            if (cancelacionSeleccionada) {
                                String respuesta = IO.readln("¿Estás seguro de que quieres cancelar " +
                                  "la reserva %d? (s/n): ".formatted(reservaACancelar.getID()));
                                if (respuesta.equalsIgnoreCase("s")) {
                                    if (numReserva == 1) usuarioLogeado.setReserva1(null);
                                    if (numReserva == 2) usuarioLogeado.setReserva2(null);

                                    IO.println("\n¡Reserva cancelada con éxito!");
                                } else IO.println("\nOperación abortada.");
                            }
                        }
                        break;

               case 4: // Ver mi perfil
                  IO.println(usuarioLogeado.pintaUsuario());
                  break;

               case 5: // Modificar mi perfil

                  do {

                     Utils.limpiaPantalla();
                     IO.println(Menus.mostrarEditarUsuario()); // Pintamos el menu para elegir la opcion que quiere editar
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
                          │ ♡ Nombre        │ %-30.30s │
                          │ ♡ Localidad     │ %-30.30s │
                          │ ♡ Dirección     │ %-30.30s │
                          │ ♡ Huéspedes     │ %-30d │
                          │ ♡ Precio noche  │ %-28.2f € │
                          ╰─────────────────────── ୨୧ ───────────────────────╯
                          """.formatted(
                          nombreVivienda,
                          localidadVivienda,
                          direccionVivienda,
                          numMaxHuespedesVivienda,
                          precioNocheVivienda));

                  // Pedimos confirmacion para crear la vivienda
                  respuestaTeclado = IO.readln("♡ ¿Guardar vivienda? (s/n): ");

                  // Si la respuesta es si, se llama al metodo de crear una vivienda y si no se cancela la operacion
                  // y vuelve al menu de usuario

                  if (respuestaTeclado.equalsIgnoreCase("s")) {
                     propietarioLogeado.crearVivienda(nombreVivienda, localidadVivienda, direccionVivienda, numMaxHuespedesVivienda, precioNocheVivienda);
                     IO.println("♡ Vivienda creada correctamente ♡");

                  } else IO.println("♡ Creación cancelada ♡");


                  break;
               case 2: // Ver mi vivienda
                  if (miVivienda == null) { // Vivienda todavía no creada.
                     IO.println("Debes crear tu vivienda primero.");
                  } else {
                     IO.println(miVivienda);
                     if (miReserva1 != null) IO.println(miReserva1.pintarReserva());
                     if (miReserva2 != null) IO.println(miReserva2.pintarReserva());
                  }
                  break;

               case 3: // Editar mi vivienda
                  if (miVivienda == null) { // Vivienda todavía no creada.
                     IO.println("Debes crear tu vivienda primero.");
                  }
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
                     IO.println(Menus.mostrarEditarPropietario()); // Pintamos el menu para elegir la opcion que quiere editar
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