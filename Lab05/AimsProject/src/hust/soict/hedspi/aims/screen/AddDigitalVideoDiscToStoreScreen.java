package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;

import javax.swing.JTextField;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private final JTextField directorField = new JTextField();
    private final JTextField lengthField = new JTextField();

    public AddDigitalVideoDiscToStoreScreen(Store store, Runnable onSaved) {
        super("Add DVD", store, onSaved);
        addBaseField("Director", directorField);
        addBaseField("Length", lengthField);
        addSaveButton();
    }

    @Override
    protected void saveMedia() {
        store.addMedia(new DigitalVideoDisc(titleField.getText(), categoryField.getText(),
                directorField.getText(), Integer.parseInt(lengthField.getText()), cost()));
    }
}
