import java.io.FileWriter;
import java.io.IOException;

public class ReportGenerator {
    public String generate(String input, String classification) {
        String report = "Reporte Chomsky Classifier\nGramática: " + input + "\nClasificación: " + classification + "\nDiagrama ASCII: S -> aSb";
        try (FileWriter writer = new FileWriter("reporte.txt")) {
            writer.write(report);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return report;
    }
}