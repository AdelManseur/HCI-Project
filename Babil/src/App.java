import javax.swing.*;
import Models.*;

public class App {
    public static void main(String[] args) throws Exception {

        JFrame frame = new JFrame("Product card example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);

        String title = "Puzzle";
        String author = "Franck Thillier";
        Double price = 2000.00;
        Double rating = 4.7;

        ImageIcon cover = new ImageIcon(App.class.getResource("/puzzle.jpg"));
        java.net.URL imgURL = App.class.getResource("/puzzle.jpg");
        if (imgURL == null) {
            System.out.println("⚠️ Image not found in classpath!");
        } else {
            System.out.println("✅ Image found: " + imgURL);
        }

        ProductCard firstBook = new ProductCard(cover, title, author, price, rating);

        JLabel label = new JLabel(cover);
        frame.add(label);
        frame.add(firstBook);
        frame.setVisible(true);
    }
}
