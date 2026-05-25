package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Book extends Media {
    private final ArrayList<String> authors = new ArrayList<>();

    public Book(String title) {
        super(title);
    }

    public Book(String title, String category, float cost) {
        super(title, category, cost);
    }

    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
        } else {
            System.out.println("Author already exists: " + authorName);
        }
    }

    public void removeAuthor(String authorName) {
        if (!authors.remove(authorName)) {
            System.out.println("Author not found: " + authorName);
        }
    }

    public List<String> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    @Override
    public String toString() {
        return String.format("%d - Book: %s - %s - Authors: %s: %.2f $",
                getId(), getTitle(), getCategory(), authors, getCost());
    }
}
