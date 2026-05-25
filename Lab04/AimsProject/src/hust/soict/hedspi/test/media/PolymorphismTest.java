package hust.soict.hedspi.test.media;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;

import java.util.ArrayList;

public class PolymorphismTest {
    public static void main(String[] args) {
        ArrayList<Media> mediaList = new ArrayList<>();
        mediaList.add(new DigitalVideoDisc("Dune", "Sci-Fi", "Denis Villeneuve", 155, 25.0f));
        mediaList.add(new Book("Effective Java", "Programming", 45.0f));
        mediaList.add(new CompactDisc("Random Access Memories", "Music", "Daft Punk", 18.0f));

        for (Media media : mediaList) {
            System.out.println(media);
        }
    }
}
