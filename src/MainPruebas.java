import Modelos.Vivienda;

void main() {
    Vivienda vivienda1 = new Vivienda("Piso en Granada", "Granada", "Pedro Antonio de Alarcon", 6, 40);
    Vivienda vivienda2 = new Vivienda("Estudio junto a la Alhambra", "Granada", "Cuesta de Gomerez", 2, 55);

    IO.println(vivienda1);
    IO.println(vivienda2);
    IO.println(Vivienda.getViviendasCreadas());



}