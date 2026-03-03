package co.uniquindio.poo;

public class FabricaPiano extends FabricaInstrumento {

    @Override
    public Instrumento crearInstrumento() {
        return new Piano();
    }

}
