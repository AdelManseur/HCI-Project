package Models;
import javax.swing.*;
import java.awt.*;

public class ProductCard extends JPanel {
    public ProductCard(ImageIcon cover, String title, String author, double price, double rating) {

        System.out.println("Cover: " + cover);
        // Set the product card layout
        setLayout(new BorderLayout());

        // Border of product card
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Book cover
        JLabel coverLabel = new JLabel(cover);
        coverLabel.setHorizontalAlignment(SwingConstants.CENTER);
        coverLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Book infos
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        JLabel authorLabel = new JLabel(author, SwingConstants.CENTER);
        JLabel priceLabel = new JLabel(price + " DA", SwingConstants.CENTER);
        JLabel ratingLabel = new JLabel(rating + "/5", SwingConstants.CENTER);

        // 'Add to cart' button
        JButton addToCart = new JButton("Add to cart");

        // Horizontal layout for price and rating
        JPanel priceAndRatingPanel = new JPanel(new GridLayout(1, 2));
        priceAndRatingPanel.add(priceLabel);
        priceAndRatingPanel.add(ratingLabel);

        // Vertical layout for all infos
        JPanel infoPanel = new JPanel(new GridLayout(4, 1));
        infoPanel.add(titleLabel);
        infoPanel.add(authorLabel);
        infoPanel.add(priceAndRatingPanel);
        infoPanel.add(addToCart);

        // Add all to product card
        add(coverLabel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.SOUTH);
    }
}
