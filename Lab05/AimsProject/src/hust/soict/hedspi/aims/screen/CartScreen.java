package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Media;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class CartScreen extends JFrame {
    private final Cart cart;
    private final DefaultTableModel tableModel =
            new DefaultTableModel(new Object[]{"Title", "Category", "Cost"}, 0);
    private final JTable table = new JTable(tableModel);
    private final JLabel totalCostLabel = new JLabel();

    public CartScreen(Cart cart) {
        super("AIMS Cart");
        this.cart = cart;
        setSize(700, 460);
        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
        refreshCart();
    }

    private java.awt.Component createButtonPanel() {
        java.awt.Panel panel = new java.awt.Panel(new FlowLayout());
        JButton playButton = new JButton("Play");
        JButton removeButton = new JButton("Remove");
        JButton placeOrderButton = new JButton("Place Order");

        playButton.addActionListener(event -> {
            Media selected = selectedMedia();
            if (selected != null) {
                cart.play(selected);
            }
        });
        removeButton.addActionListener(event -> {
            Media selected = selectedMedia();
            if (selected != null) {
                cart.removeMedia(selected);
                refreshCart();
            }
        });
        placeOrderButton.addActionListener(event -> {
            cart.empty();
            refreshCart();
            JOptionPane.showMessageDialog(this, "Order created.");
        });

        panel.add(totalCostLabel);
        panel.add(playButton);
        panel.add(removeButton);
        panel.add(placeOrderButton);
        return panel;
    }

    private Media selectedMedia() {
        int row = table.getSelectedRow();
        if (row < 0 || row >= cart.getItemsOrdered().size()) {
            JOptionPane.showMessageDialog(this, "Please select a media item.");
            return null;
        }
        return cart.getItemsOrdered().get(row);
    }

    private void refreshCart() {
        tableModel.setRowCount(0);
        for (Media media : cart.getItemsOrdered()) {
            tableModel.addRow(new Object[]{media.getTitle(), media.getCategory(), media.getCost()});
        }
        totalCostLabel.setText(String.format("Total: %.2f $", cart.totalCost()));
    }
}
