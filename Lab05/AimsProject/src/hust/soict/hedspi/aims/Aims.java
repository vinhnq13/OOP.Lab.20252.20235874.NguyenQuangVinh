package hust.soict.hedspi.aims;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.PlayerException;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;
import hust.soict.hedspi.aims.media.Track;
import hust.soict.hedspi.aims.store.Store;

import java.util.List;
import java.util.Scanner;

public class Aims {
    private static final Store store = new Store();
    private static final Cart cart = new Cart();

    public static void main(String[] args) {
        setupStore();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean exit = false;
            while (!exit) {
                showMenu();
                int option = readInt(scanner);
                switch (option) {
                    case 0:
                        exit = true;
                        System.out.println("Good bye!");
                        break;
                    case 1:
                        storeMenu(scanner);
                        break;
                    case 2:
                        updateStoreMenu(scanner);
                        break;
                    case 3:
                        cartMenu(scanner);
                        break;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            }
        }
    }

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            store.printStore();
            System.out.println("Options: ");
            System.out.println("--------------------------------");
            System.out.println("1. See a media's details");
            System.out.println("2. Add a media to cart");
            System.out.println("3. Play a media");
            System.out.println("4. See current cart");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2-3-4");
            int option = readInt(scanner);
            switch (option) {
                case 0:
                    back = true;
                    break;
                case 1:
                    Media detailMedia = askMediaInStore(scanner);
                    if (detailMedia != null) {
                        System.out.println(detailMedia);
                        mediaDetailsMenu(scanner, detailMedia);
                    }
                    break;
                case 2:
                    Media mediaToAdd = askMediaInStore(scanner);
                    if (mediaToAdd != null) {
                        cart.addMedia(mediaToAdd);
                        System.out.println("Current cart size: " + cart.getItemsOrdered().size());
                    }
                    break;
                case 3:
                    Media mediaToPlay = askMediaInStore(scanner);
                    playMedia(mediaToPlay);
                    break;
                case 4:
                    cartMenu(scanner);
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    public static void mediaDetailsMenu(Scanner scanner, Media media) {
        boolean back = false;
        while (!back) {
            System.out.println("Options: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add to cart");
            System.out.println("2. Play");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2");
            int option = readInt(scanner);
            switch (option) {
                case 0:
                    back = true;
                    break;
                case 1:
                    cart.addMedia(media);
                    break;
                case 2:
                    playMedia(media);
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    public static void updateStoreMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("Options: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add a media");
            System.out.println("2. Remove a media");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2");
            int option = readInt(scanner);
            switch (option) {
                case 0:
                    back = true;
                    break;
                case 1:
                    addMediaFromInput(scanner);
                    break;
                case 2:
                    Media media = askMediaInStore(scanner);
                    if (media != null) {
                        store.removeMedia(media);
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    public static void cartMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            cart.printCart();
            System.out.println("Options: ");
            System.out.println("--------------------------------");
            System.out.println("1. Filter medias in cart");
            System.out.println("2. Sort medias in cart");
            System.out.println("3. Remove media from cart");
            System.out.println("4. Play a media");
            System.out.println("5. Place order");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2-3-4-5");
            int option = readInt(scanner);
            switch (option) {
                case 0:
                    back = true;
                    break;
                case 1:
                    filterCart(scanner);
                    break;
                case 2:
                    sortCart(scanner);
                    break;
                case 3:
                    Media mediaToRemove = askMediaInCart(scanner);
                    if (mediaToRemove != null) {
                        cart.removeMedia(mediaToRemove);
                    }
                    break;
                case 4:
                    playMedia(askMediaInCart(scanner));
                    break;
                case 5:
                    cart.empty();
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    private static void filterCart(Scanner scanner) {
        System.out.println("Filter by (1) ID or (2) Title:");
        int option = readInt(scanner);
        if (option == 1) {
            System.out.println("Enter ID:");
            Media media = cart.searchById(readInt(scanner));
            System.out.println(media == null ? "No item found." : media);
        } else if (option == 2) {
            System.out.println("Enter title:");
            List<Media> matches = cart.searchByTitle(scanner.nextLine());
            if (matches.isEmpty()) {
                System.out.println("No item found.");
            } else {
                for (Media media : matches) {
                    System.out.println(media);
                }
            }
        }
    }

    private static void sortCart(Scanner scanner) {
        System.out.println("Sort by (1) Title or (2) Cost:");
        int option = readInt(scanner);
        if (option == 1) {
            cart.sortByTitleCost();
        } else if (option == 2) {
            cart.sortByCostTitle();
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static Media askMediaInStore(Scanner scanner) {
        System.out.println("Enter title:");
        Media media = store.search(scanner.nextLine());
        if (media == null) {
            System.out.println("Media not found.");
        }
        return media;
    }

    private static Media askMediaInCart(Scanner scanner) {
        System.out.println("Enter title:");
        List<Media> matches = cart.searchByTitle(scanner.nextLine());
        if (matches.isEmpty()) {
            System.out.println("Media not found.");
            return null;
        }
        return matches.get(0);
    }

    private static void playMedia(Media media) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException exception) {
                System.out.println(exception.getMessage());
            }
        } else if (media != null) {
            System.out.println("This media cannot be played.");
        }
    }

    private static void addMediaFromInput(Scanner scanner) {
        System.out.println("Choose type: 1. Book 2. CD 3. DVD");
        int type = readInt(scanner);
        System.out.println("Title:");
        String title = scanner.nextLine();
        System.out.println("Category:");
        String category = scanner.nextLine();
        System.out.println("Cost:");
        float cost = readFloat(scanner);
        if (type == 1) {
            store.addMedia(new Book(title, category, cost));
        } else if (type == 2) {
            System.out.println("Artist:");
            String artist = scanner.nextLine();
            store.addMedia(new CompactDisc(title, category, artist, cost));
        } else if (type == 3) {
            System.out.println("Director:");
            String director = scanner.nextLine();
            System.out.println("Length:");
            int length = readInt(scanner);
            store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
        } else {
            System.out.println("Invalid type.");
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Please enter a number:");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static float readFloat(Scanner scanner) {
        while (!scanner.hasNextFloat()) {
            scanner.nextLine();
            System.out.println("Please enter a number:");
        }
        float value = scanner.nextFloat();
        scanner.nextLine();
        return value;
    }

    private static void setupStore() {
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin", "Animation", "Ron Clements", 90, 18.99f));

        Book book = new Book("The Hound of the Baskervilles", "Detective", 20.00f);
        book.addAuthor("Arthur Conan Doyle");
        store.addMedia(book);

        CompactDisc cd = new CompactDisc("30", "Music", "Greg Kurstin", "Adele", 15.98f);
        cd.addTrack(new Track("Easy On Me", 225));
        cd.addTrack(new Track("Oh My God", 225));
        store.addMedia(cd);
    }
}
