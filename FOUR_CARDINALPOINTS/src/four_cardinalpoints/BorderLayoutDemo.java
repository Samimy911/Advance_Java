package four_cardinalpoints;

import javax.swing.*;
import java.awt.*;

public class BorderLayoutDemo {

    public static void main(String[] args) {

        // Create frame
        JFrame frame = new JFrame("BorderLayout Example");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set layout
        frame.setLayout(new BorderLayout());

        // Create panels for each region
        JPanel north = new JPanel();
        JPanel south = new JPanel();
        JPanel west = new JPanel();
        JPanel east = new JPanel();
        JPanel center = new JPanel();

        // Set preferred sizes (important for WEST & EAST width)
        west.setPreferredSize(new Dimension(100, 0));
        east.setPreferredSize(new Dimension(100, 0));
        north.setPreferredSize(new Dimension(0, 40));
        south.setPreferredSize(new Dimension(0, 40));

        // Add labels to show positions
        north.add(new JLabel("NORTH"));
        south.add(new JLabel("SOUTH"));
        west.add(new JLabel("WEST"));
        east.add(new JLabel("EAST"));
        center.add(new JLabel("CENTER"));
        
        
        north.setBackground(new Color(135, 206, 250)); // sky blue
        south.setBackground(new Color(176, 224, 230)); // powder blue
        west.setBackground(new Color(173, 216, 230));
        east.setBackground(new Color(173, 216, 230));
        center.setBackground(new Color(173, 216, 230)); // keep center clean

        // Optional: Add borders to visualize sections clearly
        north.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        south.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        west.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        east.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        center.setBorder(BorderFactory.createLineBorder(Color.BLUE));

        // Add panels to frame
        frame.add(north, BorderLayout.NORTH);
        frame.add(south, BorderLayout.SOUTH);
        frame.add(west, BorderLayout.WEST);
        frame.add(east, BorderLayout.EAST);
        frame.add(center, BorderLayout.CENTER);

        // Make visible
        frame.setVisible(true);
    }
}