package hust.soict.hedspi.aims.media;

public abstract class Disc extends Media {
    private String director;
    private int length;

    protected Disc(String title) {
        super(title);
    }

    protected Disc(String title, String category, float cost) {
        super(title, category, cost);
    }

    protected Disc(String title, String category, String director, float cost) {
        super(title, category, cost);
        this.director = director;
    }

    protected Disc(String title, String category, String director, int length, float cost) {
        super(title, category, cost);
        this.director = director;
        this.length = length;
    }

    public String getDirector() {
        return director;
    }

    public int getLength() {
        return length;
    }
}
