package hust.soict.hedspi.aims.store;

import hust.soict.hedspi.aims.media.Media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Store {
    public static final int MAX_ITEMS = 100;

    private final ArrayList<Media> itemsInStore = new ArrayList<>();

    public boolean addMedia(Media media) {
        if (itemsInStore.size() >= MAX_ITEMS) {
            System.out.println("The store is full. Cannot add more items.");
            return false;
        }
        if (itemsInStore.contains(media)) {
            System.out.println("The media already exists in the store: " + media.getTitle());
            return false;
        }
        itemsInStore.add(media);
        System.out.println("Added to store: " + media.getTitle());
        return true;
    }

    public boolean removeMedia(Media media) {
        if (itemsInStore.remove(media)) {
            System.out.println("Removed from store: " + media.getTitle());
            return true;
        }
        System.out.println("Item not found in store.");
        return false;
    }

    public Media search(String title) {
        for (Media media : itemsInStore) {
            if (media.isMatch(title)) {
                return media;
            }
        }
        return null;
    }

    public void printStore() {
        System.out.println("************* STORE *************");
        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i));
        }
        System.out.println("*********************************");
    }

    public List<Media> getItemsInStore() {
        return Collections.unmodifiableList(itemsInStore);
    }
}
