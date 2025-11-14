import java.util.*;

public class Classifier {
    private GrammarParser parser = new GrammarParser();

    public String classify(String input) {
        Map<String, List<String>> grammar = parser.parse(input);
        StringBuilder explanation = new StringBuilder("Explicación paso a paso:\n");
        boolean isType3 = true, isType2 = true, isType1 = true;

        for (Map.Entry<String, List<String>> entry : grammar.entrySet()) {
            String lhs = entry.getKey();
            for (String rhs : entry.getValue()) {
                // Tipo 3: A -> aB | a
                if (!rhs.matches("[a-z]*[A-Z]?")) {
                    isType3 = false;
                    explanation.append("Producción ").append(lhs).append(" -> ").append(rhs).append(" no es regular.\n");
                }
                // Tipo 2: A -> β (una variable en lhs)
                if (lhs.length() > 1) {
                    isType2 = false;
                    explanation.append("Lado izquierdo ").append(lhs).append(" tiene más de una variable.\n");
                }
                // Tipo 1: |α| <= |β|
                if (lhs.length() > rhs.length()) {
                    isType1 = false;
                    explanation.append("Producción viola |α| <= |β|.\n");
                }
            }
        }

        if (isType3) return "Tipo 3: Regular\n" + explanation;
        if (isType2) return "Tipo 2: Libre de Contexto\n" + explanation;
        if (isType1) return "Tipo 1: Sensible al Contexto\n" + explanation;
        return "Tipo 0: Recursivamente Enumerable\n" + explanation;
    }
}