import java.awt.Graphics2D;  // Import necesario para Graphics2D
import java.util.Map;        // Si se usa Map en el futuro, pero no en este ejemplo básico

public class Visualizer {
    public void draw(Graphics2D g, String input) {
        g.setColor(java.awt.Color.WHITE);  // Usar Color.WHITE para evitar ambigüedad
        g.drawString("Diagrama Básico (Árbol de Derivación ASCII):", 10, 20);
        // Dibujo simple: representar como texto en gráfico (ejemplo para gramática)
        String ascii = "S\n├── aSb\n└── ab";  // Ejemplo fijo; en una versión avanzada, parsear input
        g.drawString(ascii, 10, 40);
        // Para autómatas: dibujar círculos y flechas simples (extensible)
        // Ejemplo básico: g.drawOval(50, 50, 50, 50); // Círculo para estado
    }
}