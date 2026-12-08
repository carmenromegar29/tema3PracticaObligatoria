package Modelos;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.PrimitiveIterator;

public class Reserva {

    // ATRIBUTOS CLASE
    private static int reservasCreadas = 0;

    // ATRIBUTOS DE INSTANCIA
    private int identificador;
    private int noches;
    private LocalDate fechaReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int numHuespedes;
    private double precioTotal;
    private Usuario usuario;
    private Vivienda vivienda;
    // todo no se si hay que poner el atributo de no disponibilidad


    // CONSTRUCTOR
    public Reserva(int noches, LocalDate fechaEntrada, int numHuespedes, Usuario usuario, Vivienda vivienda) {
        reservasCreadas++; // Actualizamos la variable de clase cada vez que se cree una reserva
        identificador = reservasCreadas; // Asignamos al identficador el valor de reservasCreadas que se actuliza automaticamente al crear una reserva
        this.noches = noches;
        fechaReserva = LocalDate.now();
        this.fechaEntrada = fechaEntrada;
        fechaSalida = fechaEntrada.plusDays(noches);
        this.numHuespedes = numHuespedes;
        precioTotal = vivienda.getPrecioNoche() * noches;
        this.usuario = usuario;
        this.vivienda = vivienda;
    }

    // GETTERS & SETTERS
    public static int getReservasCreadas() {
        return reservasCreadas;
    }

//    public static void setReservasCreadas(int reservasCreadas) {
//        Reserva.reservasCreadas = reservasCreadas;
//    }

    public int getIdentificador() {
        return identificador;
    }

//    public void setIdentificador(int identificador) {
//        this.identificador = identificador;
//    }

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

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    // OTROS METODOS

    // Metodo que pinta la reserva

    public String pintarReserva() {

        return """

        ╭────────────────────────────────────────────╮
                    ♡ DETALLES DE TU RESERVA ♡
        ╰────────────────────────────────────────────╯

        ┌──────────────────────┬─────────────────────┐
        │       CONCEPTO       │       DETALLES      │
        ├──────────────────────┼─────────────────────┤
        │ ♡ Identificador      │ %-19d │
        │ ♡ Fecha reserva      │ %-19s │
        │ ♡ Alojamiento        │ %-19s │
        │ ♡ Fecha entrada      │ %-19s │
        │ ♡ Fecha salida       │ %-19s │
        │ ♡ Número de noches   │ %-19d │
        │ ♡ Número huéspedes   │ %-19d │
        │ ♡ Usuario            │ %-19s │
        ├──────────────────────┼─────────────────────┤
        │ ♡ PRECIO TOTAL       │ %16.2f €  │
        └──────────────────────┴─────────────────────┘

        ╰───────────────────── ୨୧ ───────────────────╯
                 ¡Que disfrutes tu estancia! ♡

        """.formatted(
                identificador,
                fechaReserva,
                vivienda.getNombre(),
                fechaEntrada,
                fechaSalida,
                noches,
                numHuespedes,
                usuario.getNombre(),
                precioTotal
        );
    }



}
