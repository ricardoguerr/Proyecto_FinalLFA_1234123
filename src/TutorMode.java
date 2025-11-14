import java.util.Random;

public class TutorMode {
    private Random rand = new Random();
    private String currentQuestion;
    private String correctAnswer;

    public String generateQuestion() {
        // Generar pregunta aleatoria
        currentQuestion = "Clasifica: S -> aSb | ab";
        correctAnswer = "Tipo 2";
        return "Pregunta: " + currentQuestion;
    }

    public String checkAnswer(String answer) {
        if (answer.equals(correctAnswer)) return "Correcto!";
        return "Incorrecto. Respuesta correcta: " + correctAnswer + ". Explicación: Producciones del tipo A -> β.";
    }
}