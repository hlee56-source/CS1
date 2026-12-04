import java.awt.*;

public class Tree {
    private int x;
    private int y;
    private int height;
    private Graphics g;

    public Tree(Graphics g, int x, int y, int height) {
        this.x = x;
        this.y = y;
        this.height = height;
        this.g = g;
    }
    public void draw() {
        g.setColor(new Color(69, 57, 45));
        g.fillRect((x - 10), y, 20, height);
        g.setColor(new Color(143, 45, 45));
        g.fillOval((x - 50), (y - height), 100, 150);
    }
}