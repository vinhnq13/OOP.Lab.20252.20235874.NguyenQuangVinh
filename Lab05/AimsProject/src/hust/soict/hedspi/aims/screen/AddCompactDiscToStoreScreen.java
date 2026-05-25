package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.store.Store;

import javax.swing.JTextField;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private final JTextField directorField = new JTextField();
    private final JTextField artistField = new JTextField();

    public AddCompactDiscToStoreScreen(Store store, Runnable onSaved) {
        super("Add CD", store, onSaved);
        addBaseField("Director", directorField);
        addBaseField("Artist", artistField);
        addSaveButton();
    }

    @Override
    protected void saveMedia() {
        store.addMedia(new CompactDisc(titleField.getText(), categoryField.getText(),
                directorField.getText(), artistField.getText(), cost()));
    }
}
