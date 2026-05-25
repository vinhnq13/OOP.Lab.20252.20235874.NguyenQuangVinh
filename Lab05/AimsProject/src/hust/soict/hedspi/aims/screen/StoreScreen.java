package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class StoreScreen extends JFrame {
    private final Store store;
    private final Cart cart;
    private final JPanel centerPanel = new JPanel(new GridLayout(0, 3, 8, 8));

    public StoreScreen(Store store, Cart cart) {
        super("AIMS Store");
        this.store = store;
        this.cart = cart;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 620);
        setLayout(new BorderLayout());
        setJMenuBar(createMenuBar());
        add(new JScrollPane(centerPanel), BorderLayout.CENTER);
        refreshStore();
    }

    private JMenuBar createMenuBar() {
        JMenu updateStore = new JMenu("Update Store");
        JMenuItem addBook = new JMenuItem("Add Book");
        JMenuItem addCd = new JMenuItem("Add CD");
        JMenuItem addDvd = new JMenuItem("Add DVD");
        addBook.addActionListener(event -> new AddBookToStoreScreen(store, this::refreshStore).setVisible(true));
        addCd.addActionListener(event -> new AddCompactDiscToStoreScreen(store, this::refreshStore).setVisible(true));
        addDvd.addActionListener(event -> new AddDigitalVideoDiscToStoreScreen(store, this::refreshStore).setVisible(true));
        updateStore.add(addBook);
        updateStore.add(addCd);
        updateStore.add(addDvd);

        JMenu view = new JMenu("View");
        JMenuItem viewCart = new JMenuItem("Cart");
        viewCart.addActionListener(event -> new CartScreen(cart).setVisible(true));
        view.add(viewCart);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(updateStore);
        menuBar.add(view);
        return menuBar;
    }

    public void refreshStore() {
        centerPanel.removeAll();
        for (hust.soict.hedspi.aims.media.Media media : store.getItemsInStore()) {
            centerPanel.add(new MediaStore(media, cart));
        }
        centerPanel.revalidate();
        centerPanel.repaint();
    }

    public static void main(String[] args) {
        Store store = new Store();
        Cart cart = new Cart();
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new Book("Clean Code", "Programming", 30.0f));
        CompactDisc cd = new CompactDisc("30", "Music", "Adele", 15.98f);
        store.addMedia(cd);
        new StoreScreen(store, cart).setVisible(true);
    }
}
