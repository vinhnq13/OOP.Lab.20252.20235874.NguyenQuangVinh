package hust.soict.hedspi.aims.cart;

import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;
import hust.soict.hedspi.aims.exception.PlayerException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private final ArrayList<Media> itemsOrdered = new ArrayList<>();

    public boolean addMedia(Media media) {
        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is full. Cannot add more items.");
            return false;
        }
        if (itemsOrdered.contains(media)) {
            System.out.println("The media already exists in the cart: " + media.getTitle());
            return false;
        }
        itemsOrdered.add(media);
        System.out.println("The media has been added: " + media.getTitle());
        return true;
    }

    public boolean removeMedia(Media media) {
        if (itemsOrdered.remove(media)) {
            System.out.println("The media has been removed: " + media.getTitle());
            return true;
        }
        System.out.println("No matching media found in the cart.");
        return false;
    }

    public float totalCost() {
        float total = 0.0f;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    public void printCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i));
        }
        System.out.printf("Total cost: %.2f $\n", totalCost());
        System.out.println("***************************************************");
    }

    public Media searchById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }

    public List<Media> searchByTitle(String title) {
        ArrayList<Media> matches = new ArrayList<>();
        for (Media media : itemsOrdered) {
            if (media.isMatch(title)) {
                matches.add(media);
            }
        }
        return matches;
    }

    public void sortByTitleCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCostTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    public void play(Media media) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException exception) {
                System.out.println(exception.getMessage());
            }
        } else {
            System.out.println("This media cannot be played.");
        }
    }

    public void empty() {
        itemsOrdered.clear();
        System.out.println("Order created. The cart is now empty.");
    }

    public List<Media> getItemsOrdered() {
        return Collections.unmodifiableList(itemsOrdered);
    }
}
