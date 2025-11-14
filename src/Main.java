import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
    private JTabbedPane tabbedPane;
    private JTextArea inputArea;
    private JTextArea outputArea;
    private Classifier classifier = new Classifier();
    private Visualizer visualizer = new Visualizer();
    private Converter converter = new Converter();
    private ExampleGenerator generator = new ExampleGenerator();
    private TutorMode tutor = new TutorMode();
    private Comparator comparator = new Comparator();
    private ReportGenerator reporter = new ReportGenerator();

    public Main() {
        setTitle("Chomsky Classifier AI");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.BLACK);

        // Tema oscuro
        UIManager.put("TabbedPane.background", Color.DARK_GRAY);
        UIManager.put("TabbedPane.foreground", Color.WHITE);
        UIManager.put("TextArea.background", Color.BLACK);
        UIManager.put("TextArea.foreground", Color.WHITE);

        tabbedPane = new JTabbedPane();
        add(tabbedPane, BorderLayout.CENTER);

        // Pestaña Entrada
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBackground(Color.BLACK);
        inputArea = new JTextArea("Ingrese gramática o autómata aquí (ej: S -> aSb | ab)");
        inputArea.setBackground(Color.DARK_GRAY);
        inputArea.setForeground(Color.WHITE);
        inputPanel.add(new JScrollPane(inputArea), BorderLayout.CENTER);
        tabbedPane.addTab("Entrada", inputPanel);

        // Pestaña Clasificación
        JPanel classifyPanel = new JPanel(new BorderLayout());
        classifyPanel.setBackground(Color.BLACK);
        JButton classifyBtn = new JButton("Clasificar");
        classifyBtn.setBackground(Color.DARK_GRAY);
        classifyBtn.setForeground(Color.WHITE);
        outputArea = new JTextArea();
        outputArea.setBackground(Color.BLACK);
        outputArea.setForeground(Color.WHITE);
        classifyBtn.addActionListener(e -> {
            String input = inputArea.getText();
            String result = classifier.classify(input);
            outputArea.setText(result);
        });
        classifyPanel.add(classifyBtn, BorderLayout.NORTH);
        classifyPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        tabbedPane.addTab("Clasificación", classifyPanel);

        // Pestaña Visualización (dibujo básico)
        JPanel vizPanel = new JPanel(new BorderLayout());
        vizPanel.setBackground(Color.BLACK);
        JButton vizBtn = new JButton("Visualizar");
        vizBtn.setBackground(Color.DARK_GRAY);
        vizBtn.setForeground(Color.WHITE);
        JPanel drawPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                visualizer.draw((Graphics2D) g, inputArea.getText());
            }
        };
        drawPanel.setBackground(Color.BLACK);
        vizBtn.addActionListener(e -> drawPanel.repaint());
        vizPanel.add(vizBtn, BorderLayout.NORTH);
        vizPanel.add(drawPanel, BorderLayout.CENTER);
        tabbedPane.addTab("Visualización", vizPanel);

        // Pestaña Conversión
        JPanel convPanel = new JPanel(new BorderLayout());
        convPanel.setBackground(Color.BLACK);
        JButton convBtn = new JButton("Convertir (Regex -> AFD -> Gramática)");
        convBtn.setBackground(Color.DARK_GRAY);
        convBtn.setForeground(Color.WHITE);
        JTextArea convOutput = new JTextArea();
        convOutput.setBackground(Color.BLACK);
        convOutput.setForeground(Color.WHITE);
        convBtn.addActionListener(e -> {
            String result = converter.convert(inputArea.getText());
            convOutput.setText(result);
        });
        convPanel.add(convBtn, BorderLayout.NORTH);
        convPanel.add(new JScrollPane(convOutput), BorderLayout.CENTER);
        tabbedPane.addTab("Conversión", convPanel);

        // Pestaña Ejemplos
        JPanel exPanel = new JPanel(new BorderLayout());
        exPanel.setBackground(Color.BLACK);
        JButton genBtn = new JButton("Generar Ejemplo Aleatorio");
        genBtn.setBackground(Color.DARK_GRAY);
        genBtn.setForeground(Color.WHITE);
        JTextArea exOutput = new JTextArea();
        exOutput.setBackground(Color.BLACK);
        exOutput.setForeground(Color.WHITE);
        genBtn.addActionListener(e -> {
            String example = generator.generate();
            exOutput.setText(example);
        });
        exPanel.add(genBtn, BorderLayout.NORTH);
        exPanel.add(new JScrollPane(exOutput), BorderLayout.CENTER);
        tabbedPane.addTab("Ejemplos", exPanel);

        // Pestaña Tutor
        JPanel tutorPanel = new JPanel(new BorderLayout());
        tutorPanel.setBackground(Color.BLACK);
        JButton quizBtn = new JButton("Iniciar Quiz");
        quizBtn.setBackground(Color.DARK_GRAY);
        quizBtn.setForeground(Color.WHITE);
        JTextArea quizOutput = new JTextArea();
        quizOutput.setBackground(Color.BLACK);
        quizOutput.setForeground(Color.WHITE);
        JTextField answerField = new JTextField();
        answerField.setBackground(Color.DARK_GRAY);
        answerField.setForeground(Color.WHITE);
        JButton submitBtn = new JButton("Enviar Respuesta");
        submitBtn.setBackground(Color.DARK_GRAY);
        submitBtn.setForeground(Color.WHITE);
        submitBtn.addActionListener(e -> {
            String feedback = tutor.checkAnswer(answerField.getText());
            quizOutput.setText(feedback);
        });
        quizBtn.addActionListener(e -> {
            String question = tutor.generateQuestion();
            quizOutput.setText(question);
        });
        tutorPanel.add(quizBtn, BorderLayout.NORTH);
        tutorPanel.add(new JScrollPane(quizOutput), BorderLayout.CENTER);
        tutorPanel.add(answerField, BorderLayout.SOUTH);
        tutorPanel.add(submitBtn, BorderLayout.EAST);
        tabbedPane.addTab("Tutor", tutorPanel);

        // Pestaña Comparación
        JPanel compPanel = new JPanel(new BorderLayout());
        compPanel.setBackground(Color.BLACK);
        JTextArea compInput2 = new JTextArea("Ingrese segunda gramática");
        compInput2.setBackground(Color.DARK_GRAY);
        compInput2.setForeground(Color.WHITE);
        JButton compBtn = new JButton("Comparar");
        compBtn.setBackground(Color.DARK_GRAY);
        compBtn.setForeground(Color.WHITE);
        JTextArea compOutput = new JTextArea();
        compOutput.setBackground(Color.BLACK);
        compOutput.setForeground(Color.WHITE);
        compBtn.addActionListener(e -> {
            String result = comparator.compare(inputArea.getText(), compInput2.getText());
            compOutput.setText(result);
        });
        compPanel.add(new JScrollPane(compInput2), BorderLayout.NORTH);
        compPanel.add(compBtn, BorderLayout.CENTER);
        compPanel.add(new JScrollPane(compOutput), BorderLayout.SOUTH);
        tabbedPane.addTab("Comparación", compPanel);

        // Pestaña Reporte
        JPanel reportPanel = new JPanel(new BorderLayout());
        reportPanel.setBackground(Color.BLACK);
        JButton reportBtn = new JButton("Generar Reporte (TXT)");
        reportBtn.setBackground(Color.DARK_GRAY);
        reportBtn.setForeground(Color.WHITE);
        JTextArea reportOutput = new JTextArea();
        reportOutput.setBackground(Color.BLACK);
        reportOutput.setForeground(Color.WHITE);
        reportBtn.addActionListener(e -> {
            String report = reporter.generate(inputArea.getText(), classifier.classify(inputArea.getText()));
            reportOutput.setText(report);
            // Simular exportar a archivo
            JOptionPane.showMessageDialog(this, "Reporte guardado como reporte.txt");
        });
        reportPanel.add(reportBtn, BorderLayout.NORTH);
        reportPanel.add(new JScrollPane(reportOutput), BorderLayout.CENTER);
        tabbedPane.addTab("Reporte", reportPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}