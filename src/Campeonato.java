import java.util.ArrayList;

public class Campeonato {
    public static void main(String[] args) {

        ArrayList<CocheDeCarreras> lista = new ArrayList<>();

        // Crear objetos
        lista.add(new PrototipoLM("Toyota", "GR010", 330, true));
        lista.add(new PrototipoLM("Peugeot", "9X8", 320, false));

        lista.add(new GranTurismo("Porsche", "911 GT3", 300, 50));
        lista.add(new GranTurismo("Ferrari", "488 GTE", 310, 40));

        // Recorrer lista
        for (CocheDeCarreras coche : lista) {
            coche.mostrarDatos();
            coche.competir();
            System.out.println("----------------------");
        }
    }
}