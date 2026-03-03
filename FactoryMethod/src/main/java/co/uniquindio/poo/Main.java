package co.uniquindio.poo;

public class Main {

    public static void main(String[] args) {

        FabricaInstrumento fabrica;

        fabrica = new FabricaGuitarra();
        fabrica.probarInstrumento();

        fabrica = new FabricaPiano();
        fabrica.probarInstrumento();

        fabrica = new FabricaBateria();
        fabrica.probarInstrumento();

    }

}