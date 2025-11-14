import java.util.*;

public class GrammarParser {
    public Map<String, List<String>> parse(String input) {
        Map<String, List<String>> grammar = new HashMap<>();
        String[] lines = input.split("\n");
        for (String line : lines) {
            if (line.contains("->")) {
                String[] parts = line.split("->");
                String lhs = parts[0].trim();
                String[] rhs = parts[1].split("\\|");
                grammar.put(lhs, Arrays.asList(rhs));
            }
        }
        return grammar;
    }
}