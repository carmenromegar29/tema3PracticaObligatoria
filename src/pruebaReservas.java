import Modelos.Propietario;
import Modelos.Reserva;
import Modelos.Usuario;
import Modelos.Vivienda;
import Utils.Utils;

void main() {
    Usuario usuario1 = new Usuario("Pepe", "pepe@gmail.com", "pass", "555121212");
    Propietario propietario1 = new Propietario("Lola", "lola@gmail.com", "pass", "555343434");

    // Pedimos los datos para crear la vivienda de propietario1.
    IO.println("Vamos a crear una vivienda para el propietario.");
    String nombreVivienda = IO.readln("Nombre: ");
    String localidad = IO.readln("Localidad: ");
    String direccion = IO.readln("Dirección: ");
    int maxHuespedes = Integer.parseInt(IO.readln("Máximo de huéspedes: "));
    double precioNoche = Double.parseDouble(IO.readln("Precio por noche: "));
    // Asignamos esa vivienda a propietario1.
    Vivienda viviendaCreada = new Vivienda(nombreVivienda, localidad, direccion, maxHuespedes, precioNoche);
    propietario1.setVivienda(viviendaCreada);
    IO.println("\nVivienda creada con éxito:");
    IO.println(propietario1.getVivienda());

    // Pedimos los datos para establecer un periodo de no disponibilidad en la vivienda de propietario1.
    IO.println("\nAhora el propietario va a establecer un periodo de no disponibilidad.");
    int anioTeclado = Integer.parseInt(IO.readln("Introduce el año de inicio: "));
    int mesTeclado = Integer.parseInt(IO.readln("Introduce el mes de inicio: "));
    int diaTeclado = Integer.parseInt(IO.readln("Introduce el día de inicio: "));
    LocalDate fechaEntrada = LocalDate.of(anioTeclado, mesTeclado, diaTeclado);
    int nochesTeclado = Integer.parseInt(IO.readln("Introduce el número de noches: "));
    // Asignamos ese periodo de no disponibilidad a la reserva1 de la vivienda de propietario1.
    Reserva periodoNoDisponibilidad = new Reserva(nochesTeclado, fechaEntrada, propietario1.getVivienda());
    propietario1.getVivienda().setReserva1(periodoNoDisponibilidad);
    IO.println("\nPeriodo de no disponibilidad establecido con éxito:");
    IO.println(propietario1.getVivienda().getReserva1());

    // Iniciamos el bucle de búsqueda de alojamiento.
    String localidadTeclado;
    do {
        // Pedimos los datos para que el usuario1 busque alojamiento.
        IO.println("\nAhora el usuario va a buscar un alojamiento.");
        localidadTeclado = IO.readln("Introduce una ciudad para buscar: ");
        // Si no hay alojamientos en esa ciudad, lo decimos y detenemos la búsqueda.
        if (!propietario1.comprobarLocalidad(localidadTeclado)) IO.println("No hay alojamientos en esa localidad");
        else {
            Vivienda viviendaEncontrada1 = propietario1.getVivienda();
            // Pedimos el resto de datos para la reserva.
            anioTeclado = Integer.parseInt(IO.readln("Introduce el año de entrada: "));
            mesTeclado = Integer.parseInt(IO.readln("Introduce el mes de entrada: "));
            diaTeclado = Integer.parseInt(IO.readln("Introduce el día de entrada: "));
            fechaEntrada = LocalDate.of(anioTeclado, mesTeclado, diaTeclado);
            nochesTeclado = Integer.parseInt(IO.readln("Introduce el número de noches: "));
            int huespedesTeclado = Integer.parseInt(IO.readln("Introduce el número de huéspedes: "));
            // Creamos la reserva temporal para comparar la disponibilidad.
            Reserva reservaBuscada = new Reserva(nochesTeclado, fechaEntrada, huespedesTeclado, usuario1, viviendaEncontrada1);

            // Validamos si el alojamiento encontrado está disponible.
            if (viviendaEncontrada1.estaDisponible(reservaBuscada) && viviendaCreada.cabenHuespedes(reservaBuscada)) {
                // Mostramos los alojamientos disponibles y con espacio para los huéspedes.
                IO.println("\nHemos encontrado los siguientes alojamientos con disponibilidad:");
                IO.println(viviendaEncontrada1);
            } else IO.println("\nNo hay alojamientos con disponibilidad en esas fechas.");

            if (viviendaCreada.cabenHuespedes(reservaBuscada) && !viviendaEncontrada1.estaDisponible(reservaBuscada)) {
                // Mostramos los alojamientos NO disponibles pero con espacio para los huéspedes.
                IO.println("\nAlojamientos sin disponibilidad en esas fechas:");
                IO.println(viviendaEncontrada1);
            }
            if (!viviendaCreada.cabenHuespedes(reservaBuscada)) {
                // Mostramos los alojamientos disponibles pero SIN espacio para los huéspedes.
                IO.println("\nAlojamientos para menos huéspedes de los que buscas:");
                IO.println(viviendaEncontrada1);
            }
            IO.println();
            Utils.pulsaTeclaContinuar();
        }
    } while (!localidadTeclado.equalsIgnoreCase("cerrar"));
}