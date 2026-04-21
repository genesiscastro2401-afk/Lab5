public class PrototipoLM extends CocheDeCarreras {
    private boolean sistemaHibrido;

    // Constructor
    public PrototipoLM(String marca, String modelo, int velocidadMaxima, boolean sistemaHibrido) {
        super(marca, modelo, velocidadMaxima);
        this.sistemaHibrido = sistemaHibrido;
    }

    @Override
    public void competir() {
        if (sistemaHibrido) {
            System.out.println("Compitiendo con sistema híbrido.");
        } else {
            System.out.println("Compitiendo con motor de combustión.");
        }
    }
}