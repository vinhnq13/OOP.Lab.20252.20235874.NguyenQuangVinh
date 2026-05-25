package hust.soict.hedspi.test.store;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();
        DigitalVideoDisc dvd = new DigitalVideoDisc("The Matrix", "Action", "Wachowski", 136, 19.75f);
        store.addMedia(dvd);
        store.printStore();
        store.removeMedia(dvd);
        store.printStore();
    }
}
