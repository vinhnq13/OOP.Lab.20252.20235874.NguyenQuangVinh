package hust.soict.hedspi.swing;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AWTAccumulator extends Frame {
    private int sum = 0;

    public AWTAccumulator() {
        setTitle("AWT Accumulator");
        setSize(360, 120);
        setLayout(new BorderLayout());

        TextField inputField = new TextField(10);
        TextField outputField = new TextField(10);
        outputField.setEditable(false);
        Button addButton = new Button("Add");

        addButton.addActionListener(event -> {
            sum += Integer.parseInt(inputField.getText());
            outputField.setText(String.valueOf(sum));
            inputField.setText("");
        });

        Panel panel = new Panel(new FlowLayout());
        panel.add(new Label("Enter an integer:"));
        panel.add(inputField);
        panel.add(addButton);
        panel.add(new Label("Sum:"));
        panel.add(outputField);
        add(panel, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                dispose();
            }
        });
    }

    public static void main(String[] args) {
        new AWTAccumulator().setVisible(true);
    }
}
