public class Carta implements Comparable<Carta> {
    private String[] paloArray = { "bastos", "copas", "espadas", "oros" };
    private String[] numArray = { "as", "2", "3", "4", "5", "6", "7", "sota", "caballo", "rey" };

    private String palo;
    private String num;

    public Carta() {
        palo = paloArray[(int) (Math.random() * 4)];
        num = numArray[(int) (Math.random() * 10)];
    }

    public String getPalo() {
        return palo;
    }

    public String getNum() {
        return num;
    }

    private int indicePalo() {
        for (int i = 0; i < paloArray.length; i++) {
            if (this.palo.equals(paloArray[i])) {
                return i;
            }
        }
        return -1;
    }

    private int indiceNum() {
        for (int i = 0; i < numArray.length; i++) {
            if (this.num.equals(numArray[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int compareTo(Carta otra) {
        int comparar = Integer.compare(this.indicePalo(), otra.indicePalo());
        if (comparar == 0) {
            comparar = Integer.compare(this.indiceNum(), otra.indiceNum());
        }
        return comparar;
    }

    @Override
    public String toString() {
        return String.format("%s de %s", num, palo);
    }

}