import Modelos.Propietario;
import Modelos.Reserva;
import Modelos.Usuario;
import Modelos.Vivienda;

void main() {
    Usuario usuario1 = new Usuario("pepe", "pepe@gmail.com", "pass", "555443322");
    Vivienda vivienda1 = new Vivienda("pisito", "Madrid", "C/ Carlos", 3, 50);
    Propietario propietaria = new Propietario("Carmen", "botijo@gmail.com", "espectacular", "0987654");
    propietaria.setVivienda(vivienda1);

    LocalDate entrada1 = LocalDate.of(2026, 12, 9);
    LocalDate entrada2 = LocalDate.of(2026, 12, 15);

    Reserva reserva1 = new Reserva(3, entrada1, propietaria.getVivienda());
    Reserva reserva2 = new Reserva(3, entrada2, propietaria.getVivienda());
    vivienda1.setReserva1(reserva1);

    IO.println(propietaria.establecerPeriodoNoDisponibilidad(3, LocalDate.of(2026, 12, 16)));
    propietaria.establecerPeriodoNoDisponibilidad(3, LocalDate.of(2026, 12, 16));
    IO.print(vivienda1.getReserva2());
}