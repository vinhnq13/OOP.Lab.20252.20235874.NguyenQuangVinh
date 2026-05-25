package hust.soict.hedspi.swing;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class NumberGrid extends JFrame {
    private final JTextField display = new JTextField();

    public NumberGrid() {
        super("Number Grid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 240);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);
        add(createButtonGrid(), BorderLayout.CENTER);
    }

    private JPanel createButtonGrid() {
        JPanel panel = new JPanel(new GridLayout(4, 3, 4, 4));
        String[] labels = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "DEL", "0", "C"};
        for (String label : labels) {
            JButton button = new JButton(label);
            button.addActionListener(event -> handleButton(label));
            panel.add(button);
        }
        return panel;
    }

    private void handleButton(String label) {
        if ("C".equals(label)) {
            display.setText("");
        } else if ("DEL".equals(label)) {
            String text = display.getText();
            display.setText(text.isEmpty() ? "" : text.substring(0, text.length() - 1));
        } else {
            display.setText(display.getText() + label);
        }
    }

    public static void main(String[] args) {
        new NumberGrid().setVisible(true);
    }
}
