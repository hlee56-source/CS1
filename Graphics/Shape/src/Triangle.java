import java.awt.*;

public class Triangle extends Shape{
    private int radius;
    public Triangle(int x, int y, int radius, Color color) {
        super(x, y, color);
        this.radius = radius;
    }

    @Override
    public void draw(Graphics g) {
        int sideLength = 2*(int)(radius*Math.cos(Math.toRadians(30)));
        int height = (int)(sideLength * Math.sin(Math.toRadians(60)));
        int[] xPoints = {getX()-(sideLength/2), getX()+(sideLength/2), getX()};
        int[] yPoints = {getY()+height/2, getY()+height/2, getY()-height/2};
        g.fillPolygon(xPoints, yPoints, 3);
    }
}
