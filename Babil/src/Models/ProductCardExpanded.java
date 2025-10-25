package Models;
import javax.swing.*;
import java.awt.*;

public class ProductCardExpanded extends JPanel {
    public ProductCardExpanded(ImageIcon cover, String title, String author, double price, double rating,
                               String type, String language, String summary, String publisher, String pages) {

        // Set the product card layout
        setLayout(new GridLayout(1, 2));

        // Border of product card expanded
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Book cover
        JLabel coverLabel = new JLabel(cover);
        coverLabel.setHorizontalAlignment(SwingConstants.CENTER);
        coverLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Book infos
        JLabel titleLabel = new JLabel("Title" + title, SwingConstants.CENTER);
        JLabel authorLabel = new JLabel("Author" + author, SwingConstants.CENTER);
        JLabel typeLabel = new JLabel("Type" + type, SwingConstants.CENTER);
        JLabel languageLabel = new JLabel("Language" + language, SwingConstants.CENTER);
        JLabel summaryLabel = new JLabel("Summary" + summary, SwingConstants.CENTER);

        // Horizontal info
        JPanel horizontalInfo = new JPanel(new GridLayout(1, 3));
        JLabel ratingLabel = new JLabel("Community rating" + rating + "/5", SwingConstants.CENTER);
        JLabel pagesLabel = new JLabel("Pages" + pages, SwingConstants.CENTER);
        JLabel publisherLabel = new JLabel("Publisher" + publisher, SwingConstants.CENTER);
        horizontalInfo.add(ratingLabel);
        horizontalInfo.add(pagesLabel);
        horizontalInfo.add(publisherLabel);

        JLabel priceLabel = new JLabel("Price" + price + " DA", SwingConstants.CENTER);

        // Horizontal layout for price and rating
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.add(titleLabel);
        infoPanel.add(authorLabel);
        infoPanel.add(typeLabel);
        infoPanel.add(languageLabel);
        infoPanel.add(summaryLabel);
        infoPanel.add(horizontalInfo);
        infoPanel.add(priceLabel);

        // Add all to product card
        add(coverLabel);
        add(infoPanel);
    }
}
