import java.awt.*;

public class Square extends Shape {
    private int width;

    public Square(int x, int y, int width, Color color) {
        super(x, y, color);
        this.width = width;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(getColor());
        g.fillRect(getX()-width/2, getY()-width/2, width, width);
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }
}
