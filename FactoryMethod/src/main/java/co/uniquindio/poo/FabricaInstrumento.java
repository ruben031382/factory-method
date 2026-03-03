package co.uniquindio.poo;

public abstract class FabricaInstrumento {

    // Factory Method
    public abstract Instrumento crearInstrumento();

    public void probarInstrumento() {

        Instrumento instrumento = crearInstrumento();

        instrumento.tocar();

    }

}
