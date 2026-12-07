import Modelos.Propietario;
import Modelos.Vivienda;

void main() {
    Vivienda vivienda1 = new Vivienda("Piso en Granada", "Granada", "Pedro Antonio de Alarcon", 6, 40);
    Vivienda vivienda2 = new Vivienda("Estudio junto a la Alhambra", "Granada", "Cuesta de Gomerez", 2, 55);

    Propietario propietario1 = new Propietario("carmen", "carmen23", "1234", 640343232);

    IO.println(vivienda1);
    IO.println(vivienda2);
    IO.println(Vivienda.getViviendasCreadas());

    IO.println(propietario1.verVivienda());



}