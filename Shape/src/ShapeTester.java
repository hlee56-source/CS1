import java.awt.Color;
import java.awt.Graphics;

import java.awt.image.BufferedImage;

import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class ShapeTester extends JPanel {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final Color BACKGROUND = Color.GRAY;

    private BufferedImage image;
    private Graphics g;

    public ShapeTester() {
        image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        g = image.getGraphics();

        drawBackground();

        Circle topLeftCircle = new Circle(0, 0, 50, Color.BLUE);
        Circle middleCircle = new Circle(200, 400, 120, Color.GREEN.brighter());
        Square leftSquare = new Square(0, 100, 100, Color.YELLOW);
        Square square = new Square(500, 200, 100, Color.RED);

        topLeftCircle.draw(g);	// ensure only 25% of the blue circle appears on screen
        middleCircle.draw(g);
        leftSquare.draw(g);	// ensure only 50% of the yellow square appears on the screen
        square.draw(g);
    }

    /**
     * Draws the background
     */
    public void drawBackground() {
        g.setColor(BACKGROUND);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    public void paintComponent(Graphics g) {
        g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Shape Tester");
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocation(50, 100);
        frame.setContentPane(new ShapeTester());
        frame.setVisible(true);
    }

}