import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        ArrayList<Tanulo> tanulok = new ArrayList<>();

        RandomAccessFile raf;
        try {
            raf = new RandomAccessFile("csoportAdatai.txt", "r");
            raf.readLine();
            String sor;
            while ((sor = raf.readLine()) != null) {
                String[] split = new String(sor.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8).split(";");
                int[] jegyek = new int[split[1].split(",").length];
                for (int i = 0; i < split[1].split(",").length; i++) {
                    jegyek[i] = Integer.parseInt(split[1].split(",")[i]);
                }
                HashMap<String, Double> atlagok = new HashMap<>();
                for (int i = 0; i < split[2].split(",").length; i++) {
                    atlagok.put(split[2].split(",")[i].split(":")[0], Double.parseDouble(split[2].split(",")[i].split(":")[1]));
                }

                tanulok.add(new Tanulo(split[0], jegyek, atlagok));
            }
            raf.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Legjobb tanuló
        double legjobbAtlag = 0;
        for (int i = 0; i < tanulok.size(); i++) {
            double atlag = 0;
            for (int j = 0; j < tanulok.get(i).getJegyek().length; j++) {
                atlag += tanulok.get(i).getJegyek()[j];
            }
            atlag /= tanulok.get(i).getJegyek().length;
            if (atlag > legjobbAtlag) {
                legjobbAtlag = atlag;
            }
        }
        System.out.println(legjobbAtlag);
    }
}