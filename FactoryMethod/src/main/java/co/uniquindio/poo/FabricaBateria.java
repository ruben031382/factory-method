package co.uniquindio.poo;

public class FabricaBateria extends FabricaInstrumento {

    @Override
    public Instrumento crearInstrumento() {
        return new Bateria();
    }

}
