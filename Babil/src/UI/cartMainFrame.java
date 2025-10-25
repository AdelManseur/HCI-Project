package UI;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.awt.*;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import Models.ProductCard;

public class cartMainFrame extends JPanel {
    public cartMainFrame(List<Map<String, String>> books, int numBooks) {
        int numRows = numBooks / 3;
        setLayout(new GridLayout(numRows, 3));

        // If cart is empty
        if(books.isEmpty()) {
            
            return;
        }

        Map<String, String> currenBook = new HashMap<>();
        for (int i = 0; i < numBooks; i++) {
            currenBook = books.get(i);
            currenBook.get("currenBook");
            ImageIcon image = new ImageIcon(currenBook.get("coverUrl"));
            String title = currenBook.get("title");
            String author = currenBook.get("author");
            double price = toDouble(currenBook.get("price"));
            double rating = toDouble(currenBook.get("rating"));
            ProductCard product = new ProductCard(image, title, author, price, rating);
            add(product);
        }
    }
}
