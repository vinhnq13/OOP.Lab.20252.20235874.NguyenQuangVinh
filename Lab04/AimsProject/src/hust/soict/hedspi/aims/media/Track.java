package hust.soict.hedspi.aims.media;

public class Track implements Playable {
    private final String title;
    private final int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
    public void play() {
        if (length <= 0) {
            System.out.println("Track cannot be played because its length is non-positive.");
            return;
        }
        System.out.println("Playing track: " + title);
        System.out.println("Track length: " + length);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Track)) {
            return false;
        }
        Track other = (Track) obj;
        return length == other.length && title.equalsIgnoreCase(other.title);
    }

    @Override
    public int hashCode() {
        return 31 * title.toLowerCase().hashCode() + length;
    }

    @Override
    public String toString() {
        return String.format("Track: %s - %d", title, length);
    }
}
