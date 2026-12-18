import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.util.ArrayList;
import java.awt.geom.AffineTransform;

public class Shapes extends JPanel {
    public void paintComponent(Graphics g) {
        Square square = new Square(400, 100, 100, Color.BLUE);
        Rectangle rectangle = new Rectangle(50, 50, 30, 100, Color.RED);
        Triangle triangle = new Triangle(500, 500, 80, Color.YELLOW);
        square.draw(g);
        rectangle.draw(g);
        triangle.draw(g);
    }

    public static void main (String[] args) {
        //creates a frame and sets it's properties
        JFrame frame = new JFrame("Shapes!");
        frame.setSize(1000, 800);
        frame.setLocation(0, 0);
        //frame.setResizable(false);
        //tells the Java program to exit when the graphics window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //put the panel on the frame and make it visible
        frame.setContentPane(new Shapes());
        frame.setVisible(true);
    }
}