import java.util.HashMap;
import java.util.Arrays;

public class Tanulo {
    private String nev;
    private int[] jegyek;
    private HashMap<String, Double> atlagok;

    // Konstruktor
    public Tanulo(String nev, int[] jegyek, HashMap<String, Double> atlagok) {
        this.nev = nev;
        this.jegyek = jegyek;
        this.atlagok = atlagok;
    }

    // Getterek
    public String getNev() {
        return nev;
    }

    public int[] getJegyek() {
        return jegyek;
    }

    public HashMap<String, Double> getAtlagok() {
        return atlagok;
    }

    // Setterek
    public void setNev(String nev) {
        this.nev = nev;
    }

    public void setJegyek(int[] jegyek) {
        this.jegyek = jegyek;
    }

    public void setAtlagok(HashMap<String, Double> atlagok) {
        this.atlagok = atlagok;
    }

    @Override
    public String toString() {
        return nev + " " + Arrays.toString(jegyek) + " " + atlagok;
    }
}