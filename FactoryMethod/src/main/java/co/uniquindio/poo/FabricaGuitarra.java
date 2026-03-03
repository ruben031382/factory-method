package co.uniquindio.poo;

public class FabricaGuitarra extends FabricaInstrumento {

    @Override
    public Instrumento crearInstrumento() {
        return new Guitarra();
    }

}
