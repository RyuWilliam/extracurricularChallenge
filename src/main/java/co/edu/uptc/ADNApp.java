package co.edu.uptc;

import javax.swing.*;
import java.awt.*;

public class ADNApp extends JFrame {

    private final ADNWorker worker;
    private ADNChain chain;
    private final JTextArea outputArea;

    public ADNApp() {
        worker = new ADNWorker();

        // Configuración de ventana
        setTitle("Simulador de Cadenas de ADN");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel izquierdo con botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(6, 1, 5, 5)); // ahora 6 botones

        JButton btnGenerar = new JButton("1. Generar cadena");
        JButton btnContar = new JButton("2. Contar Citosinas");
        JButton btnCambiar = new JButton("3. Cambiar Timinas por Adeninas");
        JButton btnInvertir = new JButton("4. Invertir cadena");
        JButton btnComplementaria = new JButton("5. Cadena complementaria");
        JButton btnReset = new JButton("🔄 Reset");

        buttonPanel.add(btnGenerar);
        buttonPanel.add(btnContar);
        buttonPanel.add(btnCambiar);
        buttonPanel.add(btnInvertir);
        buttonPanel.add(btnComplementaria);
        buttonPanel.add(btnReset);

        // Área de salida
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        // Añadir a la ventana
        add(buttonPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // Eventos
        btnGenerar.addActionListener(e -> {
            chain = worker.generateChain(10);
            outputArea.setText("Cadena generada:\n" + chain.getChain());
        });

        btnContar.addActionListener(e -> {
            if (chain == null) return;
            int count = worker.countNucleotid('C', chain);
            outputArea.append("\n\nCitosinas encontradas: " + count);
        });

        btnCambiar.addActionListener(e -> {
            if (chain == null) return;
            worker.switchNucleotids('T', 'A', chain);
            outputArea.append("\n\nCadena (T -> A):\n" + chain.getChain());
        });

        btnInvertir.addActionListener(e -> {
            if (chain == null) return;
            worker.invert(chain);
            outputArea.append("\n\nCadena invertida:\n" + chain.getChain());
        });

        btnComplementaria.addActionListener(e -> {
            if (chain == null) return;
            ADNChain complement = worker.complement(chain);
            outputArea.append("\n\nCadena complementaria:\n" + complement.getChain());
        });

        btnReset.addActionListener(e -> {
            chain = null;
            outputArea.setText("");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ADNApp().setVisible(true);
        });
    }
}
