package hust.soict.hedspi.test.cart;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        cart.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        cart.addMedia(new Book("Clean Code", "Programming", 30.0f));
        cart.printCart();
        System.out.println("Search by id 1: " + cart.searchById(1));
        System.out.println("Search by title Star Wars: " + cart.searchByTitle("Star Wars"));
        cart.sortByCostTitle();
        cart.printCart();
    }
}
