package UI;
import java.awt.*;
import javax.swing.*;

public class Header extends JPanel {
    public Header() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Logo
        ImageIcon logo = new ImageIcon("Logo.svg");
        JLabel logoLabel = new JLabel(logo);

        // Search bar
        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));

            // Search field
            JTextField searchField = new JTextField();
            searchField.setPreferredSize(new Dimension(250, 30));
            searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            searchField.setToolTipText("Search products...");

            // Search button
            JButton searchButton = new JButton("Search");

            // When user clicks the 'Search' utton or presses Enter
            searchButton.addActionListener(e -> {
                String query = searchField.getText();
                System.out.println("Searching for: " + query);
                // Here you can filter product list or update UI
            });
            searchField.addActionListener(e -> searchButton.doClick());

        // 🧩 Add components to panel
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        // Cart button
        ImageIcon cartIcon = new ImageIcon("Cart.svg");
        JButton cartButton = new JButton(cartIcon);

        add(logoLabel);
        add(searchPanel);
        add(cartButton);
    }
}
