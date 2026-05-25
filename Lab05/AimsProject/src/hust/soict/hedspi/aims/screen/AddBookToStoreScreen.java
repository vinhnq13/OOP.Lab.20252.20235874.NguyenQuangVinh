package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    public AddBookToStoreScreen(Store store, Runnable onSaved) {
        super("Add Book", store, onSaved);
        addSaveButton();
    }

    @Override
    protected void saveMedia() {
        store.addMedia(new Book(titleField.getText(), categoryField.getText(), cost()));
    }
}
