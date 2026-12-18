import java.awt.*;

public class Rectangle extends Square {
    private int height;
    public Rectangle(int x, int y, int width, int height, Color color) {
        super(x, y, width, color);
        this.height = height;
    }
    public void draw(Graphics g) {
        g.setColor(getColor());
        g.fillRect(getX()-getWidth()/2, getY()-height/2, getWidth(), height);
    }
}
