public class GranTurismo extends CocheDeCarreras {
    private int pesoExtraLastre;

    // Constructor
    public GranTurismo(String marca, String modelo, int velocidadMaxima, int pesoExtraLastre) {
        super(marca, modelo, velocidadMaxima);
        this.pesoExtraLastre = pesoExtraLastre;
    }

    @Override
    public void competir() {
        System.out.println("Compitiendo con un lastre extra de " + pesoExtraLastre + " kg.");
        System.out.println("El piloto ajusta su conducción para mantener el rendimiento.");
    }
}
