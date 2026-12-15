package Modelos;

import java.time.LocalDate;

public class Reserva {

    // ATRIBUTOS CLASE
    private static int reservasCreadas = 0;

    // ATRIBUTOS DE INSTANCIA
    private final int ID;
    private final boolean ES_PERIODO_NO_DISPONIBILIDAD;
    private String nombreUsuario;
    private String nombreVivienda;
    private int noches;
    private LocalDate fechaReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int numHuespedes;
    private double precioNoche;
    private double precioTotal;

    // CONSTRUCTOR completo para tests.
    public Reserva(int noches, LocalDate fechaEntrada, int numHuespedes, Usuario usuario, Vivienda vivienda) {
        reservasCreadas++; // Actualizamos la variable de clase cada vez que se cree una reserva.
        ID = reservasCreadas; // Asignamos al id el valor de reservasCreadas.
        ES_PERIODO_NO_DISPONIBILIDAD = false;
        nombreUsuario = usuario.getNombre();
        nombreVivienda = vivienda.getNombre();
        this.noches = noches;
        fechaReserva = LocalDate.now();
        this.fechaEntrada = fechaEntrada;
        fechaSalida = fechaEntrada.plusDays(noches);
        this.numHuespedes = numHuespedes;
        precioNoche = vivienda.getPrecioNoche();
        precioTotal = precioNoche * noches;
    }

    // CONSTRUCTOR para usuarios al iniciar la búsqueda de alojamiento.
    public Reserva(int noches, LocalDate fechaEntrada, int numHuespedes, Usuario usuario) {
        reservasCreadas++; // Actualizamos la variable de clase cada vez que se cree una reserva.
        ID = reservasCreadas; // Asignamos al id el valor de reservasCreadas.
        ES_PERIODO_NO_DISPONIBILIDAD = false;
        nombreUsuario = usuario.getNombre();
        this.noches = noches;
        fechaReserva = LocalDate.now();
        this.fechaEntrada = fechaEntrada;
        fechaSalida = fechaEntrada.plusDays(noches);
        this.numHuespedes = numHuespedes;
    }

    // CONSTRUCTOR para usuarios al completar la búsqueda de alojamiento.
    public Reserva(Reserva reserva, Vivienda vivienda) {
        ID = reserva.ID;
        ES_PERIODO_NO_DISPONIBILIDAD = false;
        nombreUsuario = reserva.nombreUsuario;
        nombreVivienda = vivienda.getNombre();
        noches = reserva.noches;
        fechaReserva = reserva.fechaReserva;
        fechaEntrada = reserva.fechaEntrada;
        fechaSalida = reserva.fechaSalida;
        numHuespedes = reserva.numHuespedes;
        precioNoche = vivienda.getPrecioNoche();
        precioTotal = precioNoche * noches;
    }

    // CONSTRUCTOR como periodo de no disponibilidad para propietarios.
    public Reserva(int noches, LocalDate fechaEntrada, Vivienda vivienda) {
        reservasCreadas++; // Actualizamos la variable de clase cada vez que se cree una reserva
        ID = reservasCreadas; // Asignamos al id el valor de reservasCreadas.
        ES_PERIODO_NO_DISPONIBILIDAD = true;
        nombreVivienda = vivienda.getNombre();
        this.noches = noches;
        fechaReserva = LocalDate.now();
        this.fechaEntrada = fechaEntrada;
        fechaSalida = fechaEntrada.plusDays(noches);
    }

    // GETTERS & SETTERS
    public static int getReservasCreadas() {
        return reservasCreadas;
    }
    public static void setReservasCreadas(int reservasCreadas) {
        Reserva.reservasCreadas = reservasCreadas;
    }
    public int getID() {
        return ID;
    }
    public boolean isES_PERIODO_NO_DISPONIBILIDAD() {
        return ES_PERIODO_NO_DISPONIBILIDAD;
    }
    public int getNoches() {
        return noches;
    }
    public void setNoches(int noches) {
        this.noches = noches;
    }
    public LocalDate getFechaReserva() {
        return fechaReserva;
    }
    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }
    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }
    public LocalDate getFechaSalida() {
        return fechaSalida;
    }
    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    public int getNumHuespedes() {
        return numHuespedes;
    }
    public void setNumHuespedes(int numHuespedes) {
        this.numHuespedes = numHuespedes;
    }
    public double getPrecioNoche() {
        return precioNoche;
    }
    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }
    public double getPrecioTotal() {
        return precioTotal;
    }
    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    // OTROS METODOS

    // Metodo que comprueba si 2 reservas se solapan en el tiempo.
    public boolean seSolapaCon(Reserva reserva) {
        return !fechaEntrada.isAfter(reserva.getFechaSalida()) && !fechaSalida.isBefore(reserva.getFechaEntrada());
    }

    // Metodo que asigna el precio por noche y total a la reserva, pasándole la vivienda sobre la que se hace.
    public void asignarPrecio(Vivienda vivienda) {
        setPrecioNoche(vivienda.getPrecioNoche());
        setPrecioTotal(precioNoche * noches);
    }

    // toString

    @Override
    public String toString() {
        return "Reserva{}";
    }

    // Metodo que pinta la reserva.
    public String pintarReserva() {
        if (!ES_PERIODO_NO_DISPONIBILIDAD) return """
        ╭────────────────────────────────────────────╮
            ♡ DETALLES DE TU RESERVA con ID: %d ♡
        ╰────────────────────────────────────────────╯
        ┌─────────────────┬──────────────────────────┐
        │ ♡ Usuario       │ %-19s │
        │ ♡ Vivienda      │ %-19s │
        │ ♡ Noches        │ %-19s │
        │ ♡ Realizada el  │ %-19s │
        │ ♡ Entrada       │ %-19s │
        │ ♡ Salida        │ %-19s │
        │ ♡ Huéspedes     │ %-19d │
        │ ♡ Precio noche  │ %-19.2f │
        │ ♡ Precio total  │ %-19.2f │
        ╰───────────────────── ୨୧ ───────────────────╯
                 ¡Que disfrutes tu estancia! ♡
        """.formatted(ID, nombreUsuario, nombreVivienda, noches, fechaReserva, fechaEntrada, fechaSalida, numHuespedes, precioNoche, precioTotal);

        else return """
        ╭────────────────────────────────────────────╮
            ♡ DETALLES DE TU RESERVA con ID: %d ♡
                 PERIODO DE NO DISPONIBILIDAD
        ╰────────────────────────────────────────────╯
        ┌─────────────────┬──────────────────────────┐
        │ ♡ Vivienda      │ %-19s │
        │ ♡ Noches        │ %-19s │
        │ ♡ Realizada el  │ %-19s │
        │ ♡ Entrada       │ %-19s │
        │ ♡ Salida        │ %-19s │
        ╰───────────────────── ୨୧ ───────────────────╯
        """.formatted(ID, nombreVivienda, noches, fechaReserva, fechaEntrada, fechaSalida);
    }

    public String muestraReserva() {
        return """
                ╭───────────────────────────────────────────────────────╮
                          ♡ DETALLES DE LA RESERVA con ID: %d ♡
                ╰───────────────────────────────────────────────────────╯
                ┌─────────────────┬─────────────────────────────────────┐
                │ ♡ Usuario       │ %-35s │
                │ ♡ Vivienda      │ %-35s │
                │ ♡ Noches        │ %-35s │
                │ ♡ Realizada el  │ %-35s │
                │ ♡ Entrada       │ %-35s │
                │ ♡ Salida        │ %-35s │
                │ ♡ Huéspedes     │ %-35d │
                │ ♡ Precio noche  │ %-35s │
                │ ♡ Precio total  │ %-35s │
                ╰───────────────────── ୨୧ ──────────────────────────────╯
                        
                """.formatted(ID, nombreUsuario, nombreVivienda, noches, fechaReserva, fechaEntrada, fechaSalida,
                numHuespedes, String.format("%.2f €", precioNoche), String.format("%.2f €", precioTotal));
    }
}
