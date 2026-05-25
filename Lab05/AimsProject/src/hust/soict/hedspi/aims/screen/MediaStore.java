package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.PlayerException;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

public class MediaStore extends JPanel {
    private final Media media;
    private final Cart cart;

    public MediaStore(Media media, Cart cart) {
        this.media = media;
        this.cart = cart;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(180, 140));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.BOLD, 16));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel cost = new JLabel(String.format("%.2f $", media.getCost()));
        cost.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton addButton = new JButton("Add to cart");
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.addActionListener(event -> {
            cart.addMedia(media);
            JOptionPane.showMessageDialog(this, "Added to cart: " + media.getTitle());
        });

        add(title);
        add(cost);
        add(addButton);

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            playButton.addActionListener(event -> playMedia());
            add(playButton);
        }
    }

    private void playMedia() {
        try {
            ((Playable) media).play();
            JOptionPane.showMessageDialog(this, "Playing: " + media.getTitle());
        } catch (PlayerException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Cannot play",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
