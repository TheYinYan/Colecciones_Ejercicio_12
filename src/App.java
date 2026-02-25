import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap<String, Integer> listPuntos = new HashMap<>();
        listPuntos.put("as", 11);
        listPuntos.put("3", 10);
        listPuntos.put("sota", 2);
        listPuntos.put("caballo", 3);
        listPuntos.put("rey", 4);

        ArrayList<Carta> listaCartas = new ArrayList<>();
        Carta carta = new Carta();
        Carta cartaAnterior = carta;
        for (int i = 0; i < 5; i++) {
            cartaAnterior = carta;
            carta = new Carta();
            while (carta.getNum().equals(cartaAnterior.getNum()) && carta.getPalo().equals(cartaAnterior.getPalo())) {
                carta = new Carta();
            }
            listaCartas.add(carta);
        }

        listaCartas.sort(null);

        int puntos = 0;

        for (Carta carta2 : listaCartas) {
            for (String figura : listPuntos.keySet()) {
                if (carta2.getNum().equals(figura) || carta2.getPalo().equals(figura)) {
                    puntos += listPuntos.get(figura);
                }
            }
        }

        for (Carta carta2 : listaCartas) {
            System.out.println(carta2);
        }
        System.out.printf("Tienes %d puntos",puntos);

    }
}
