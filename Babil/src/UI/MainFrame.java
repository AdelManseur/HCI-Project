package UI;
import javax.swing.*;

import Models.ProductCard;

import java.awt.*;
import java.util.*;
import java.util.List;

public class MainFrame extends JPanel {
    public MainFrame(List<Map<String, String>> books, int numBooks) {
        int numRows = numBooks / 4;
        setLayout(new GridLayout(numRows, 4));

        // If books list is empty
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
