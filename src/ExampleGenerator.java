import java.util.Random;

public class ExampleGenerator {
    private Random rand = new Random();

    public String generate() {
        int type = rand.nextInt(4);
        switch (type) {
            case 0: return "Tipo 0: S -> aSb | ab | c"; // Ejemplo simplificado
            case 1: return "Tipo 1: AB -> aB | a";
            case 2: return "Tipo 2: S -> aSb | ab";
            case 3: return "Tipo 3: S -> aS | b";
        }
        return "";
    }
}