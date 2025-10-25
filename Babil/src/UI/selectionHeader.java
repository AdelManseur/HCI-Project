package UI;
import java.awt.*;
import javax.swing.*;

public class selectionHeader extends JPanel {
    selectionHeader() {
        setLayout(new GridLayout(1, 8));

        JButton newBooks = new JButton("▾ New Books");
        JButton novels = new JButton("▾ Novels");
        JButton thriller = new JButton("▾ Thriller");
        JButton science = new JButton("▾ Science");
        JButton history = new JButton("▾ History");
        JButton career = new JButton("▾ Career");
        JButton sport = new JButton("▾ Sport");
        JButton food = new JButton("▾ Food");

        add(newBooks);
        add(novels);
        add(thriller);
        add(science);
        add(history);
        add(career);
        add(sport);
        add(food);
    };
}
