package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.aims.store.Store;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;

public abstract class AddItemToStoreScreen extends JFrame {
    protected final Store store;
    private final Runnable onSaved;
    protected final JTextField titleField = new JTextField();
    protected final JTextField categoryField = new JTextField();
    protected final JTextField costField = new JTextField();

    protected AddItemToStoreScreen(String title, Store store, Runnable onSaved) {
        super(title);
        this.store = store;
        this.onSaved = onSaved;
        setSize(420, 280);
        setLayout(new GridLayout(0, 1));
        addBaseField("Title", titleField);
        addBaseField("Category", categoryField);
        addBaseField("Cost", costField);
    }

    protected void addBaseField(String label, JTextField field) {
        JPanel row = new JPanel(new GridLayout(1, 2));
        row.add(new JLabel(label));
        row.add(field);
        add(row);
    }

    protected void addSaveButton() {
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(event -> {
            saveMedia();
            onSaved.run();
            dispose();
        });
        add(saveButton);
    }

    protected float cost() {
        return Float.parseFloat(costField.getText());
    }

    protected abstract void saveMedia();
}
