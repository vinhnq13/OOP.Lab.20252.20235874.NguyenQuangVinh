package hust.soict.hedspi.swing;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.FlowLayout;

public class SwingAccumulator extends JFrame {
    private int sum = 0;

    public SwingAccumulator() {
        super("Swing Accumulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 120);

        JTextField inputField = new JTextField(10);
        JTextField outputField = new JTextField(10);
        outputField.setEditable(false);
        JButton addButton = new JButton("Add");
        addButton.addActionListener(event -> {
            sum += Integer.parseInt(inputField.getText());
            outputField.setText(String.valueOf(sum));
            inputField.setText("");
        });

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("Enter an integer:"));
        panel.add(inputField);
        panel.add(addButton);
        panel.add(new JLabel("Sum:"));
        panel.add(outputField);
        add(panel);
    }

    public static void main(String[] args) {
        new SwingAccumulator().setVisible(true);
    }
}
